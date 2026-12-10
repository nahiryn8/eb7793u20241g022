package com.coldchain.storage.platform.u20241g022.Bookings.interfaces.rest.transform;

import com.coldchain.storage.platform.u20241g022.Bookings.application.commands.RecordSpeciesObservationCommand;
import com.coldchain.storage.platform.u20241g022.Bookings.interfaces.rest.resources.CreateSpeciesObservationResource;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Assembler that transforms a {@link CreateSpeciesObservationResource} into a
 * {@link RecordSpeciesObservationCommand}.
 *
 * @author u20241g022
 */
public final class CreateSpeciesObservationCommandFromResourceAssembler {

    private static final DateTimeFormatter OBSERVED_AT_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private CreateSpeciesObservationCommandFromResourceAssembler() {
    }

    /**
     * Transforms the request resource into a command, parsing the structured observedAt string.
     *
     * @param resource the request resource
     * @return the assembled command
     * @throws IllegalArgumentException when observedAt does not match the required pattern
     */
    public static RecordSpeciesObservationCommand toCommandFromResource(CreateSpeciesObservationResource resource) {
        return new RecordSpeciesObservationCommand(
                resource.ColdRoomId(),
                resource.BookingDnaTag(),
                resource.threatLevel(),
                toLocalDateTime(resource.observedAt()));
    }

    private static LocalDateTime toLocalDateTime(String observedAt) {
        try {
            return LocalDateTime.parse(observedAt, OBSERVED_AT_FORMATTER);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException(
                    "observedAt must match the strict pattern yyyy-MM-dd HH:mm:ss", ex);
        }
    }
}
