package com.coldchain.storage.platform.u20241g022.Bookings.interfaces.rest.resources;

import com.coldchain.storage.platform.u20241g022.Bookings.domain.model.valueobjects.ThreatLevel;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Request resource used to record a new species observation.
 *
 * <p>The {@code id} is not requested because it is generated automatically by the underlying
 * relational persistence strategy. {@code observedAt} is received as a structured string following
 * the strict pattern {@code yyyy-MM-dd HH:mm:ss}.</p>
 *
 * @param ColdRoomId the room profile identifier
 * @param BookingDnaTag     the genetic sequencing tag strictly starting with BIO-DNA 2.0;
 * @param threatLevel        the threat level of the observed Booking
 * @param observedAt         the observation date and time as a structured string
 * @author u20241g022
 */
@Schema(
        name = "CreateSpeciesObservationRequest",
        description = "Payload used to record a species observation",
        example = "{\"ColdRoomId\": 1, \"BookingDnaTag\": \"BIO-DNA 2.0; mangrove sample checksum "
                + "5f70bf18f0881123282436c6e3b132178ea688f4ff1e4d1f2c6b6b8f7d4a9c11\", "
                + "\"threatLevel\": \"VULNERABLE\", \"observedAt\": \"2026-01-15 08:30:00\"}"
)
public record CreateSpeciesObservationResource(
        @NotNull(message = "ColdRoomId is required")
        @Schema(description = "room profile identifier", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
        Long ColdRoomId,

        @NotNull(message = "BookingDnaTag is required")
        @Size(max = 512, message = "BookingDnaTag must not exceed 512 characters")
        @Pattern(
                regexp = "^BIO-DNA 2\\.0;.*[a-fA-F0-9]{64}$",
                message = "BookingDnaTag must start strictly with BIO-DNA 2.0; followed by a valid SHA-256 checksum")
        @Schema(
                description = "Genetic sequencing tag of the observed Booking",
                example = "BIO-DNA 2.0; mangrove sample checksum 5f70bf18f0881123282436c6e3b132178ea688f4ff1e4d1f2c6b6b8f7d4a9c11",
                requiredMode = Schema.RequiredMode.REQUIRED)
        String BookingDnaTag,

        @NotNull(message = "threatLevel is required")
        @Schema(description = "Threat level of the observed Booking", example = "VULNERABLE",
                requiredMode = Schema.RequiredMode.REQUIRED)
        ThreatLevel threatLevel,

        @NotNull(message = "observedAt is required")
        @Pattern(
                regexp = "\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}",
                message = "observedAt must match the strict pattern yyyy-MM-dd HH:mm:ss")
        @Schema(
                description = "Observation date and time with the strict pattern yyyy-MM-dd HH:mm:ss",
                example = "2026-01-15 08:30:00",
                requiredMode = Schema.RequiredMode.REQUIRED)
        String observedAt
) {
}
