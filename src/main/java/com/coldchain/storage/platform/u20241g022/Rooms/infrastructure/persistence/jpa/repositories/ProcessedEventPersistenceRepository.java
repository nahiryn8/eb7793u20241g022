package com.coldchain.storage.platform.u20241g022.Rooms.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.platform.u20241g022.Rooms.infrastructure.persistence.jpa.entities.ProcessedEventPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for {@link ProcessedEventPersistenceEntity}.
 *
 * @author u20241g022
 */
@Repository
public interface ProcessedEventPersistenceRepository
        extends JpaRepository<ProcessedEventPersistenceEntity, Long> {

    /**
     * Checks whether an observation identifier has already been processed.
     *
     * @param observationId the observation identifier
     * @return {@code true} when it was already processed
     */
    boolean existsByObservationId(Long observationId);
}
