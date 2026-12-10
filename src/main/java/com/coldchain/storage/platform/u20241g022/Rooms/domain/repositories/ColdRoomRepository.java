package com.coldchain.storage.platform.u20241g022.Rooms.domain.repositories;

import com.coldchain.storage.platform.u20241g022.Rooms.domain.model.aggregates.ColdRoom;

import java.util.List;
import java.util.Optional;

/**
 * Repository port for the {@link ColdRoom} aggregate.
 *
 * @author u20241g022
 */
public interface ColdRoomRepository {

    /**
     * Finds a room profile by its identifier.
     *
     * @param id the room profile identifier
     * @return an optional room profile
     */
    Optional<ColdRoom> findById(Long id);

    /**
     * Returns all room profiles.
     *
     * @return the list of room profiles
     */
    List<ColdRoom> findAll();

    /**
     * Persists a room profile.
     *
     * @param ColdRoom the aggregate to persist
     * @return the persisted aggregate
     */
    ColdRoom save(ColdRoom ColdRoom);

    /**
     * Checks whether a room profile exists.
     *
     * @param id the room profile identifier
     * @return {@code true} when it exists
     */
    boolean existsById(Long id);

    /**
     * Checks whether a room code is already registered.
     *
     * @param roomCode the room code
     * @return {@code true} when it exists
     */
    boolean existsByroomCode(String roomCode);

    /**
     * Persists a base room profile using its predefined seed identifier.
     *
     * @param ColdRoom the aggregate
     */
    void insertSeed(ColdRoom ColdRoom);
}
