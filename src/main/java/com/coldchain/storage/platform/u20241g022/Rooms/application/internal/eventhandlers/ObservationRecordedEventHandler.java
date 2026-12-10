package com.coldchain.storage.platform.u20241g022.Rooms.application.internal.eventhandlers;

import com.coldchain.storage.platform.u20241g022.Rooms.application.commands.UpdateLastObservationCommand;
import com.coldchain.storage.platform.u20241g022.Rooms.application.commandservices.ColdRoomCommandService;
import com.coldchain.storage.platform.u20241g022.Rooms.domain.repositories.ProcessedEventRepository;
import com.coldchain.storage.platform.u20241g022.Rooms.shared.application.result.ApplicationError;
import com.coldchain.storage.platform.u20241g022.Rooms.shared.application.result.Result;
import com.coldchain.storage.platform.u20241g022.Bookings.domain.model.events.ObservationRecordedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Asynchronous event handler for the distributed {@link ObservationRecordedEvent}.
 *
 * <p>Guarantees booking integrity through an idempotent consumption process backed by an event
 * control table, executed inside a single transaction that applies optimistic locking on the
 * {@code ColdRoom} aggregate to prevent telemetry collisions under massive concurrent access.</p>
 *
 * @author u20241g022
 */
@Service
@Slf4j
public class ObservationRecordedEventHandler {

    private final ProcessedEventRepository processedEventRepository;
    private final ColdRoomCommandService ColdRoomCommandService;

    public ObservationRecordedEventHandler(
            ProcessedEventRepository processedEventRepository,
            ColdRoomCommandService ColdRoomCommandService) {
        this.processedEventRepository = processedEventRepository;
        this.ColdRoomCommandService = ColdRoomCommandService;
    }

    /**
     * Consumes an {@link ObservationRecordedEvent} updating the booking telemetry of the
     * related room profile.
     *
     * @param event the distributed domain event
     */
    @Async
    @Transactional
    @EventListener(ObservationRecordedEvent.class)
    public void on(ObservationRecordedEvent event) {
        if (processedEventRepository.existsByObservationId(event.observationId())) {
            log.info("Observation {} already processed, skipping for idempotent consumption",
                    event.observationId());
            return;
        }

        try {
            var result = ColdRoomCommandService.handle(new UpdateLastObservationCommand(
                    event.ColdRoomId(),
                    event.observationId(),
                    event.threatLevel().name()));
            if (result instanceof Result.Failure<Long, ApplicationError> failure) {
                log.warn("Observation {} could not update room {}: {}",
                        event.observationId(),
                        event.ColdRoomId(),
                        failure.error().message());
                return;
            }
            processedEventRepository.recordProcessedObservation(event.observationId());
            log.info("Observation {} recorded on room {} with threat level {}",
                    event.observationId(), event.ColdRoomId(), event.threatLevel());
        } catch (OptimisticLockingFailureException ex) {
            log.warn("Optimistic locking collision on room {} while processing observation {}: {}",
                    event.ColdRoomId(), event.observationId(), ex.getMessage());
        }
    }
}
