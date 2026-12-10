package com.coldchain.storage.platform.u20241g022.Bookings.infrastructure.persistence.jpa.assemblers;

import com.coldchain.storage.platform.u20241g022.Bookings.domain.model.aggregates.SpeciesObservation;
import com.coldchain.storage.platform.u20241g022.Bookings.infrastructure.persistence.jpa.entities.SpeciesObservationPersistenceEntity;

/**
 * Static assembler between the species observation domain and persistence representations.
 *
 * @author u20241g022
 */
public final class SpeciesObservationPersistenceAssembler {

    private SpeciesObservationPersistenceAssembler() {
    }

    /**
     * Transforms a persistence entity into its domain aggregate representation.
     *
     * @param entity the persistence entity
     * @return the domain aggregate
     */
    public static SpeciesObservation toDomainFromPersistence(SpeciesObservationPersistenceEntity entity) {
        if (entity == null) {
            return null;
        }
        return SpeciesObservation.reconstitute(
                entity.getId(),
                entity.getColdRoomId(),
                entity.getBookingDnaTag(),
                entity.getThreatLevel(),
                entity.getObservedAt());
    }

    /**
     * Transforms a domain aggregate into its persistence entity representation.
     *
     * @param speciesObservation the domain aggregate
     * @return the persistence entity
     */
    public static SpeciesObservationPersistenceEntity toPersistenceFromDomain(SpeciesObservation speciesObservation) {
        if (speciesObservation == null) {
            return null;
        }
        var entity = new SpeciesObservationPersistenceEntity();
        if (speciesObservation.getId() != null) {
            entity.setId(speciesObservation.getId());
        }
        entity.setColdRoomId(speciesObservation.getColdRoomId());
        entity.setBookingDnaTag(speciesObservation.getBookingDnaTag());
        entity.setThreatLevel(speciesObservation.getThreatLevel());
        entity.setObservedAt(speciesObservation.getObservedAt());
        return entity;
    }
}
