package com.coldchain.storage.platform.u20241g022.Rooms.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u20241g022.Rooms.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u20241g022.Rooms.domain.repositories.ColdRoomRepository;
import com.coldchain.storage.platform.u20241g022.Rooms.infrastructure.persistence.jpa.assemblers.ColdRoomPersistenceAssembler;
import com.coldchain.storage.platform.u20241g022.Rooms.infrastructure.persistence.jpa.repositories.ColdRoomPersistenceRepository;
import com.coldchain.storage.platform.u20241g022.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository adapter that bridges the room profile domain repository port with Spring Data JPA.
 *
 * @author u20241g022
 */
@Repository
public class ColdRoomRepositoryImpl implements ColdRoomRepository {

    private final ColdRoomPersistenceRepository ColdRoomPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public ColdRoomRepositoryImpl(
            ColdRoomPersistenceRepository ColdRoomPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.ColdRoomPersistenceRepository = ColdRoomPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public Optional<ColdRoom> findById(Long id) {
        return ColdRoomPersistenceRepository.findById(id)
                .map(ColdRoomPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<ColdRoom> findAll() {
        return ColdRoomPersistenceRepository.findAll().stream()
                .map(ColdRoomPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public ColdRoom save(ColdRoom ColdRoom) {
        var entity = ColdRoom.getId() == null
                ? ColdRoomPersistenceAssembler.toPersistenceFromDomain(ColdRoom)
                : ColdRoomPersistenceRepository.findById(ColdRoom.getId())
                        .map(managed -> ColdRoomPersistenceAssembler.toPersistenceFromDomain(
                                ColdRoom, managed))
                        .orElseGet(() -> ColdRoomPersistenceAssembler.toPersistenceFromDomain(ColdRoom));
        var saved = ColdRoomPersistenceRepository.save(entity);
        domainEventPublisher.publishAndClearEvents(ColdRoom);
        return ColdRoomPersistenceAssembler.toDomainFromPersistence(saved);
    }

    @Override
    public boolean existsById(Long id) {
        return ColdRoomPersistenceRepository.existsById(id);
    }

    @Override
    public boolean existsByroomCode(String roomCode) {
        return ColdRoomPersistenceRepository.existsByroomCode(roomCode);
    }

    @Override
    public void insertSeed(ColdRoom ColdRoom) {
        var bookingMetrics = ColdRoom.getbookingMetrics();
        ColdRoomPersistenceRepository.insertSeed(
                ColdRoom.getId(),
                ColdRoom.getroomCode(),
                ColdRoom.getProtectedactiveBookingId(),
                bookingMetrics.speciesRichnessIndex(),
                bookingMetrics.roomDegradationRate());
    }
}
