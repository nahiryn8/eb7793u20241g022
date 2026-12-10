package com.coldchain.storage.platform.u20241g022.Bookings.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u20241g022.Rooms.shared.infrastructure.events.DomainEventPublisher;
import com.coldchain.storage.platform.u20241g022.Bookings.domain.model.aggregates.SpeciesObservation;
import com.coldchain.storage.platform.u20241g022.Bookings.domain.repositories.SpeciesObservationRepository;
import com.coldchain.storage.platform.u20241g022.Bookings.infrastructure.persistence.jpa.assemblers.SpeciesObservationPersistenceAssembler;
import com.coldchain.storage.platform.u20241g022.Bookings.infrastructure.persistence.jpa.repositories.SpeciesObservationPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository adapter that bridges the species observation domain repository port with Spring Data JPA.
 *
 * <p>Once the observation is persisted and the relational identifier is generated, it registers and
 * publishes the distributed {@code ObservationRecordedEvent}.</p>
 *
 * @author u20241g022
 */
@Repository
public class SpeciesObservationRepositoryImpl implements SpeciesObservationRepository {

    private final SpeciesObservationPersistenceRepository speciesObservationPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public SpeciesObservationRepositoryImpl(
            SpeciesObservationPersistenceRepository speciesObservationPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.speciesObservationPersistenceRepository = speciesObservationPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public SpeciesObservation save(SpeciesObservation speciesObservation) {
        var saved = speciesObservationPersistenceRepository.save(
                SpeciesObservationPersistenceAssembler.toPersistenceFromDomain(speciesObservation));
        var persistedSpeciesObservation = SpeciesObservationPersistenceAssembler.toDomainFromPersistence(saved);
        persistedSpeciesObservation.registerObservationRecordedEvent();
        domainEventPublisher.publishAndClearEvents(persistedSpeciesObservation);
        return persistedSpeciesObservation;
    }

    @Override
    public Optional<SpeciesObservation> findById(Long id) {
        return speciesObservationPersistenceRepository.findById(id)
                .map(SpeciesObservationPersistenceAssembler::toDomainFromPersistence);
    }
}
