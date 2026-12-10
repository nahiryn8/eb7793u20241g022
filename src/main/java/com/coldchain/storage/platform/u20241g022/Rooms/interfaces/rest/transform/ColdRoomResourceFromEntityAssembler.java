package com.coldchain.storage.platform.u20241g022.Rooms.interfaces.rest.transform;

import com.coldchain.storage.platform.u20241g022.Rooms.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u20241g022.Rooms.interfaces.rest.resources.bookingMetricsResource;
import com.coldchain.storage.platform.u20241g022.Rooms.interfaces.rest.resources.ColdRoomResource;

/**
 * Assembler that transforms a {@link ColdRoom} aggregate into a {@link ColdRoomResource}.
 *
 * @author u20241g022
 */
public final class ColdRoomResourceFromEntityAssembler {

    private ColdRoomResourceFromEntityAssembler() {
    }

    /**
     * Transforms a room profile aggregate into its REST resource representation.
     *
     * @param ColdRoom the room profile aggregate
     * @return the assembled resource without audit attributes
     */
    public static ColdRoomResource toResourceFromEntity(ColdRoom ColdRoom) {
        if (ColdRoom == null) {
            return null;
        }
        var bookingMetrics = ColdRoom.getbookingMetrics();
        return new ColdRoomResource(
                ColdRoom.getId(),
                ColdRoom.getroomCode(),
                ColdRoom.getProtectedactiveBookingId(),
                new bookingMetricsResource(
                        bookingMetrics.speciesRichnessIndex(),
                        bookingMetrics.roomDegradationRate()),
                ColdRoom.conservationStatus().name());
    }
}
