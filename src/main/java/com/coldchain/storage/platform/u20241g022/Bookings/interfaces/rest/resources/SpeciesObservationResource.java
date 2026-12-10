package com.coldchain.storage.platform.u20241g022.Bookings.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.coldchain.storage.platform.u20241g022.Bookings.domain.model.valueobjects.ThreatLevel;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Species observation resource.
 *
 * <p>Excludes the internal audit attributes {@code createdAt} and {@code updatedAt} as well as the
 * calculated {@code conservationStatus}, which does not belong to the static state of the resource.</p>
 *
 * @param id                 generated observation identifier
 * @param ColdRoomId room profile identifier
 * @param BookingDnaTag     genetic sequencing tag of the observed Booking
 * @param threatLevel        threat level of the observed Booking
 * @param observedAt         observation date and time
 * @author u20241g022
 */
@Schema(
        name = "SpeciesObservationResponse",
        description = "Recorded species observation information",
        example = "{\"id\": 1, \"ColdRoomId\": 1, \"BookingDnaTag\": \"BIO-DNA 2.0; sample checksum "
                + "5f70bf18f0881123282436c6e3b132178ea688f4ff1e4d1f2c6b6b8f7d4a9c11\", "
                + "\"threatLevel\": \"VULNERABLE\", \"observedAt\": \"2026-01-15 08:30:00\"}"
)
public record SpeciesObservationResource(
        @Schema(description = "Generated observation identifier", example = "1")
        Long id,

        @Schema(description = "room profile identifier", example = "1")
        Long ColdRoomId,

        @Schema(description = "Genetic sequencing tag of the observed Booking")
        String BookingDnaTag,

        @Schema(description = "Threat level of the observed Booking", example = "VULNERABLE")
        ThreatLevel threatLevel,

        @Schema(description = "Observation date and time", example = "2026-01-15 08:30:00")
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime observedAt
) {
}
