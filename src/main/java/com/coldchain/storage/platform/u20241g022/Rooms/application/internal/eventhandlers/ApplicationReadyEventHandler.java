package com.coldchain.storage.platform.u20241g022.Rooms.application.internal.eventhandlers;

import com.coldchain.storage.platform.u20241g022.Rooms.application.commands.SeedRoomsCommand;
import com.coldchain.storage.platform.u20241g022.Rooms.application.commandservices.ColdRoomCommandService;
import com.coldchain.storage.platform.u20241g022.Rooms.shared.application.result.ApplicationError;
import com.coldchain.storage.platform.u20241g022.Rooms.shared.application.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Application lifecycle handler that seeds the base room profiles when the application is ready.
 *
 * @author u20241g022
 */
@Service
@Slf4j
public class ApplicationReadyEventHandler {

    private final ColdRoomCommandService ColdRoomCommandService;

    public ApplicationReadyEventHandler(ColdRoomCommandService ColdRoomCommandService) {
        this.ColdRoomCommandService = ColdRoomCommandService;
    }

    /**
     * Handles the Spring application-ready event and triggers the room profile data seeding.
     *
     * @param event Spring Boot readiness event
     */
    @EventListener(ApplicationReadyEvent.class)
    public void on(ApplicationReadyEvent event) {
        var applicationName = event.getApplicationContext().getId();
        log.info("Starting room profiles data seeding for {}", applicationName);
        var result = ColdRoomCommandService.handle(new SeedRoomsCommand());
        result.toOptional().ifPresent(seeded -> log.info("room profiles data seeding finished with {} new records for {}",
                seeded, applicationName));
        if (result instanceof Result.Failure<Integer, ApplicationError> failure) {
            log.error("room profiles data seeding failed for {}: {}",
                    applicationName, failure.error().message());
        }
    }
}
