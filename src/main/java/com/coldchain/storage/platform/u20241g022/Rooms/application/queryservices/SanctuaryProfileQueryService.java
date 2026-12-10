package com.coldchain.storage.platform.u20241g022.Rooms.application.queryservices;

import com.coldchain.storage.platform.u20241g022.Rooms.application.queries.GetAllRoomsQuery;
import com.coldchain.storage.platform.u20241g022.Rooms.application.queries.GetColdRoomByIdQuery;
import com.coldchain.storage.platform.u20241g022.Rooms.domain.model.aggregates.ColdRoom;

import java.util.List;
import java.util.Optional;

/**
 * Application query service for the conservation bounded context.
 *
 * @author u20241g022
 */
public interface ColdRoomQueryService {

    /**
     * Retrieves a room profile by its identifier.
     *
     * @param query the query
     * @return an optional room profile
     */
    Optional<ColdRoom> handle(GetColdRoomByIdQuery query);

    /**
     * Retrieves all the room profiles.
     *
     * @param query the query
     * @return the list of room profiles
     */
    List<ColdRoom> handle(GetAllRoomsQuery query);
}
