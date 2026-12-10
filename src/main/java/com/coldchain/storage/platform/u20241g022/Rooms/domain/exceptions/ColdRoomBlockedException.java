package com.coldchain.storage.platform.u20241g022.Rooms.domain.exceptions;
import com.coldchain.storage.platform.u20241g022.shared.domain.exceptions.DomainException;

/**
 * Domain exception raised when a room profile is blocked under the ecological contingency
 * protocol and therefore rejects any write operation.
 *
 * @author u20241g022
 */
public class ColdRoomBlockedException extends DomainException {

    /**
     * Creates the exception for a blocked room profile.
     *
     * @param roomCode the blocked room code
     */
    public ColdRoomBlockedException(String roomCode) {
        super("room_PROFILE_BLOCKED",
                "room profile %s is under a critical alert contingency protocol".formatted(roomCode));
    }
}
