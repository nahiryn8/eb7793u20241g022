package com.coldchain.storage.platform.u20241g022.Bookings.domain.repositories;

import java.util.Optional;

import com.coldchain.storage.platform.u20241g022.Bookings.domain.model.aggregates.SpeciesObservation;

/**
 * Repository port for the {@link SpeciesObservation} aggregate.
 *
 * @author u20241g022
 */
public interface StorageBookingRepository {

    /**
     * Persists a species observation and publishes its domain events.
     *
     * @param speciesObservation the aggregate to persist
     * @return the persisted aggregate
     */
    SpeciesObservation save(SpeciesObservation speciesObservation);

    /**
     * Finds a species observation by its identifier.
     *
     * @param id the observation identifier
     * @return an optional species observation
     */
    Optional<SpeciesObservation> findById(Long id);
}
