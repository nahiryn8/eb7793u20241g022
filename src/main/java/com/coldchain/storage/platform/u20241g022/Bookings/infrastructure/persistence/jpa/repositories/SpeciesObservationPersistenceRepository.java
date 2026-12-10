package com.coldchain.storage.platform.u20241g022.Bookings.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.platform.u20241g022.Bookings.infrastructure.persistence.jpa.entities.SpeciesObservationPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for {@link SpeciesObservationPersistenceEntity}.
 *
 * @author u20241g022
 */
@Repository
public interface SpeciesObservationPersistenceRepository
        extends JpaRepository<SpeciesObservationPersistenceEntity, Long> {
}
