package com.coldchain.storage.platform.u20241g022.Rooms.domain.repositories;

/**
 * Repository port for the event control table that guarantees idempotent consumption of
 * distributed domain events.
 *
 * @author u20241g022
 */
public interface ProcessedEventRepository {

    /**
     * Checks whether an observation identifier has already been processed.
     *
     * @param observationId the observation identifier carried by the domain event
     * @return {@code true} when the event was already consumed
     */
    boolean existsByObservationId(Long observationId);

    /**
     * Records an observation identifier as processed.
     *
     * @param observationId the observation identifier carried by the domain event
     */
    void recordProcessedObservation(Long observationId);
}
