package com.coldchain.storage.platform.u20241g022.Rooms.application.internal.commandservices;

import com.coldchain.storage.platform.u20241g022.Rooms.conservation.application.commands.SeedRoomsCommand;
import com.coldchain.storage.platform.u20241g022.Rooms.conservation.application.commands.UpdateLastObservationCommand;
import com.coldchain.storage.platform.u20241g022.Rooms.conservation.application.commands.UpdateColdRoomCommand;
import com.coldchain.storage.platform.u20241g022.Rooms.conservation.application.commandservices.ColdRoomCommandService;
import com.coldchain.storage.platform.u20241g022.Rooms.conservation.domain.exceptions.ColdRoomNotFoundException;
import com.coldchain.storage.platform.u20241g022.Rooms.conservation.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u20241g022.Rooms.conservation.domain.repositories.ColdRoomRepository;
import com.coldchain.storage.platform.u20241g022.Rooms.shared.application.result.ApplicationError;
import com.coldchain.storage.platform.u20241g022.Rooms.shared.application.result.Result;
import com.coldchain.storage.platform.u20241g022.Rooms.shared.domain.exceptions.DomainException;
import com.coldchain.storage.platform.u20241g022.Rooms.shared.domain.model.valueobjects.Metrics;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Application service that executes conservation commands.
 *
 * @author u20241g022
 */
@Service
public class ColdRoomCommandService implements ColdRoomCommandService {

    private static final List<SeedDefinition> SEED_DEFINITIONS = List.of(
            new SeedDefinition(1L, "CC-420001",  "LIM01", 12000, KG),
            new SeedDefinition(2L, "CC-420002",  "LIM02", 85.5, 78.2, TON),
            new SeedDefinition(3L, "CC-420003",  "LIM03", 0, 52.0, KG),
            new SeedDefinition(4L, "CC-420004",  "LIM04", 645075, 91.8, KG);

    private final ColdRoomRepository ColdRoomRepository;

    public ColdRoomCommandService(ColdRoomRepository ColdRoomRepository) {
        this.ColdRoomRepository = ColdRoomRepository;
    }

    @Override
    public Result<ColdRoom, ApplicationError> handle(UpdateColdRoomCommand command) {
        try {
            var ColdRoom = ColdRoomRepository.findById(command.ColdRoomId())
                    .orElseThrow(() -> new ColdRoomNotFoundException(command.ColdRoomId()));
            var ecologicalMetrics = new Metrics(command.speciesRichnessIndex(), command.habitatDegradationRate());
            var updatedColdRoom =
                    ColdRoom.updateEcologicalParameters(command.protectedactiveBookingId(), ecologicalMetrics);
            return Result.success(ColdRoomRepository.save(updatedColdRoom));
        } catch (DomainException ex) {
            return Result.failure(new ApplicationError(ex.getErrorCode(), ex.getMessage()));
        } catch (IllegalArgumentException ex) {
            return Result.failure(ApplicationError.validationError("parameters", ex.getMessage()));
        }
    }

    @Override
    public Result<Long, ApplicationError> handle(UpdateLastObservationCommand command) {
        try {
            var ColdRoom = ColdRoomRepository.findById(command.ColdRoomId())
                    .orElseThrow(() -> new ColdRoomNotFoundException(command.ColdRoomId()));
            ColdRoom.applyObservationRecorded(command.observationId(), command.threatLevel());
            ColdRoomRepository.save(ColdRoom);
            return Result.success(command.ColdRoomId());
        } catch (DomainException ex) {
            return Result.failure(new ApplicationError(ex.getErrorCode(), ex.getMessage()));
        }
    }

    @Override
    public Result<Integer, ApplicationError> handle(SeedRoomsCommand command) {
        try {
            var seeded = 0;
            for (var definition : SEED_DEFINITIONS) {
                if (ColdRoomRepository.existsByroomCode(definition.roomCode())) {
                    continue;
                }
                var ColdRoom = ColdRoom.reconstitute(
                        definition.id(),
                        definition.roomCode(),
                        definition.locationcode(),
                        new Metrics(definition.speciesRichnessIndex(), definition.habitatDegradationRate()),
                        null,
                        null);
                ColdRoomRepository.insertSeed(ColdRoom);
                seeded++;
            }
            return Result.success(seeded);
        } catch (IllegalArgumentException ex) {
            return Result.failure(ApplicationError.validationError("room-profiles", ex.getMessage()));
        }
    }

    private record SeedDefinition(
            Long id,
            String roomCode,
            String locationcode
    }
}
