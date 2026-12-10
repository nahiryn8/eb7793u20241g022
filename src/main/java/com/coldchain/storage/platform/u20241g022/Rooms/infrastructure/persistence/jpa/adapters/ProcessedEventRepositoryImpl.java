package com.coldchain.storage.platform.u20241g022.Rooms.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u20241g022.Rooms.domain.repositories.ProcessedEventRepository;
import com.coldchain.storage.platform.u20241g022.Rooms.infrastructure.persistence.jpa.entities.ProcessedEventPersistenceEntity;
import com.coldchain.storage.platform.u20241g022.Rooms.infrastructure.persistence.jpa.repositories.ProcessedEventPersistenceRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository adapter that bridges the event control domain repository port with Spring Data JPA.
 *
 * @author u20241g022
 */
@Repository
public class ProcessedEventRepositoryImpl implements ProcessedEventRepository {

    private final ProcessedEventPersistenceRepository processedEventPersistenceRepository;

    public ProcessedEventRepositoryImpl(ProcessedEventPersistenceRepository processedEventPersistenceRepository) {
        this.processedEventPersistenceRepository = processedEventPersistenceRepository;
    }

    @Override
    public boolean existsByObservationId(Long observationId) {
        return processedEventPersistenceRepository.existsByObservationId(observationId);
    }

    @Override
    public void recordProcessedObservation(Long observationId) {
        processedEventPersistenceRepository.save(new ProcessedEventPersistenceEntity(observationId));
    }
}
