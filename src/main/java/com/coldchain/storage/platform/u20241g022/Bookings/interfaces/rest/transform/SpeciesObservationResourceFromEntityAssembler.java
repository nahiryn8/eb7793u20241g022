package com.coldchain.storage.platform.u20241g022.Bookings.interfaces.rest.transform;

import com.coldchain.storage.platform.u20241g022.Bookings.domain.model.aggregates.SpeciesObservation;
import com.coldchain.storage.platform.u20241g022.Bookings.interfaces.rest.resources.SpeciesObservationResource;

/**
 * Assembler that transforms a {@link SpeciesObservation} aggregate into a
 * {@link SpeciesObservationResource}.
 *
 * @author u20241g022
 */
public final class SpeciesObservationResourceFromEntityAssembler {

    private SpeciesObservationResourceFromEntityAssembler() {
    }

    /**
     * Transforms a species observation aggregate into its REST resource representation.
     *
     * @param speciesObservation the species observation aggregate
     * @return the assembled resource without audit attributes
     */
    public static SpeciesObservationResource toResourceFromEntity(SpeciesObservation speciesObservation) {
        if (speciesObservation == null) {
            return null;
        }
        return new SpeciesObservationResource(
                speciesObservation.getId(),
                speciesObservation.getColdRoomId(),
                speciesObservation.getBookingDnaTag(),
                speciesObservation.getThreatLevel(),
                speciesObservation.getObservedAt());
    }
}
