package com.coldchain.storage.platform.u20241g022.Rooms.application.commands;

/**
 * Command that updates a cold room.
 *
 * @author u20241g022
 */
public record UpdateColdRoomCommand(
        Long ColdRoomId,
        Integer protectedactiveBookingId,
        Double speciesRichnessIndex,
        Double roomDegradationRate) {
}
