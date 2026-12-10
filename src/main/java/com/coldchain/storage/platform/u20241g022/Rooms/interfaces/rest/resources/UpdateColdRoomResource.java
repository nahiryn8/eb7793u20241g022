package com.coldchain.storage.platform.u20241g022.Rooms.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

/**
 * Request resource used to update the booking parameters of a room profile.
 *
 * @param protectedactiveBookingId      mandatory protected activeBookingId between 50 and 500000
 * @param speciesRichnessIndex   mandatory species richness index between 0.0 and 100.0
 * @param roomDegradationRate mandatory room degradation rate between 0.0 and 1.0
 * @author u20241g022
 */
@Schema(
        name = "UpdateColdRoomRequest",
        description = "booking parameters used to update a rooms room profile",
        example = "{\"protectedactiveBookingId\": 13000, \"bookingMetrics\": {\"speciesRichnessIndex\": 85.0, \"roomDegradationRate\": 0.10}}"
)
public record UpdateColdRoomResource(
        @NotNull(message = "protectedactiveBookingId is required")
        @Min(value = 0, message = "protectedactiveBookingId must be at least 0")
        @Max(value = 999, message = "protectedactiveBookingId must not exceed 999")
        @Schema(description = "Protected activeBookingId of the room", example = "13000", requiredMode = Schema.RequiredMode.REQUIRED)
        Integer protectedactiveBookingId,

        @NotNull(message = "speciesRichnessIndex is required")
        @DecimalMin(value = "0.0", message = "speciesRichnessIndex must be at least 0.0")
        @DecimalMax(value = "100.0", message = "speciesRichnessIndex must not exceed 100.0")
        @Schema(description = "Species richness index of the room", example = "85.0", requiredMode = Schema.RequiredMode.REQUIRED)
        Double speciesRichnessIndex,

        @NotNull(message = "roomDegradationRate is required")
        @DecimalMin(value = "0.0", message = "roomDegradationRate must be at least 0.0")
        @DecimalMax(value = "1.0", message = "roomDegradationRate must not exceed 1.0")
        @Schema(description = "room degradation rate of the room", example = "0.10", requiredMode = Schema.RequiredMode.REQUIRED)
        Double roomDegradationRate
) {
}
