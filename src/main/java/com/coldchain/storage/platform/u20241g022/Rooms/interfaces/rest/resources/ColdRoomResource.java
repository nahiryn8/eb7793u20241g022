package com.coldchain.storage.platform.u20241g022.Rooms.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * room profile resource.
 *
 * <p>Excludes the internal audit attributes {@code createdAt} and {@code updatedAt}.
 * {@code conservationStatus} is calculated at runtime by the domain and is not persisted.</p>
 *
 * @param id                 room profile unique identifier
 * @param roomCode      room code following the strict pattern IUCN-SAN-XXXXX
 * @param protectedactiveBookingId  protected activeBookingId of the room
 * @param bookingMetrics  booking metrics of the room
 * @param conservationStatus calculated conservation status of the room
 * @author u20241g022
 */
@Schema(
        name = "ColdRoomResponse",
        description = "rooms room profile information",
        example = "{\"id\": 1, \"roomCode\": \"IUCN-SAN-00101\", \"protectedactiveBookingId\": 12500, "
                + "\"bookingMetrics\": {\"speciesRichnessIndex\": 84.5, \"roomDegradationRate\": 0.08}, "
                + "\"conservationStatus\": \"STABLE\"}"
)
public record ColdRoomResource(
        @Schema(description = "room profile unique identifier", example = "1")
        Long id,

        @Schema(description = "room code", example = "IUCN-SAN-00101")
        String roomCode,

        @Schema(description = "Protected activeBookingId", example = "12500")
        Integer protectedactiveBookingId,

        @Schema(description = "booking metrics")
        bookingMetricsResource bookingMetrics,

        @Schema(description = "Calculated conservation status", example = "STABLE")
        String conservationStatus
) {
}
