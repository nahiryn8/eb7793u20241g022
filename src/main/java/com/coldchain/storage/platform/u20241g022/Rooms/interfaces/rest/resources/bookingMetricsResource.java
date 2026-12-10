package com.coldchain.storage.platform.u20241g022.Rooms.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * booking metrics resource.
 *
 * @author u20241g022
 */
@Schema(
        name = "bookingMetrics",
        description = "booking metrics of a rooms room",
        example = "{\"speciesRichnessIndex\": 84.5, \"roomDegradationRate\": 0.08}"
)
public record bookingMetricsResource(
        @Schema(description = "Species richness index of the room", example = "84.5")
        Double speciesRichnessIndex,

        @Schema(description = "room degradation rate of the room", example = "0.08")
        Double roomDegradationRate
) {
}
