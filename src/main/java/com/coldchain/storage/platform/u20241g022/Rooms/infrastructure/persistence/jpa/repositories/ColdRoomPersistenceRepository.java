package com.coldchain.storage.platform.u20241g022.Rooms.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.platform.u20241g022.Rooms.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * Spring Data JPA repository for {@link ColdRoomPersistenceEntity}.
 *
 * @author u20241g022
 */
@Repository
public interface ColdRoomPersistenceRepository
        extends JpaRepository<ColdRoomPersistenceEntity, Long> {

    /**
     * Checks whether a room code is already registered.
     *
     * @param roomCode the room code
     * @return {@code true} when it exists
     */
    boolean existsByroomCode(String roomCode);

    /**
     * Inserts a base room profile using its predefined seed identifier.
     *
     * @param id                       the seed identifier
     * @param roomCode            the room code
     * @param protectedactiveBookingId        the protected activeBookingId
     * @param speciesRichnessIndex     the species richness index
     * @param roomDegradationRate   the room degradation rate
     */
    @Modifying
    @Transactional
    @Query(value = """
            INSERT INTO room_profiles
                (id, room_code, protected_activeBookingId, species_richness_index,
                 room_degradation_rate, version, created_at, updated_at)
            VALUES (:id, :roomCode, :protectedactiveBookingId, :speciesRichnessIndex,
                    :roomDegradationRate, 0, NOW(6), NOW(6))
            """, nativeQuery = true)
    void insertSeed(
            @Param("id") Long id,
            @Param("roomCode") String roomCode,
            @Param("protectedactiveBookingId") Integer protectedactiveBookingId,
            @Param("speciesRichnessIndex") Double speciesRichnessIndex,
            @Param("roomDegradationRate") Double roomDegradationRate);
}
