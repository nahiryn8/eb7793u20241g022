package com.coldchain.storage.platform.u20241g022.Rooms.application.commandservices;

import com.coldchain.storage.platform.u20241g022.Rooms.application.commands.SeedRoomsCommand;
import com.coldchain.storage.platform.u20241g022.Rooms.application.commands.UpdateLastRoomCommand;
import com.coldchain.storage.platform.u20241g022.Rooms.application.commands.UpdateColdRoomCommand;
import com.coldchain.storage.platform.u20241g022.Rooms.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u20241g022.shared.application.result.ApplicationError;
import com.coldchain.storage.platform.u20241g022.shared.application.result.Result;

/**
 * Application command service for the conservation bounded context.
 *
 * @author u20241g022
 */
public interface ColdRoomCommandService {

    Result<ColdRoom, ApplicationError> handle(UpdateColdRoomCommand command);


    Result<Long, ApplicationError> handle(UpdateLastObservationCommand command);


    Result<Integer, ApplicationError> handle(SeedRoomsCommand command);
}
