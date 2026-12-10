package com.coldchain.storage.platform.u20241g022.Rooms.domain.exceptions;

import com.coldchain.storage.platform.u20241g022.Rooms.shared.domain.exceptions.DomainException;

/**
 * Domain exception raised when a room profile cannot be found.
 *
 * @author u20241g022
 */
public class ColdRoomNotFoundException extends DomainException {

    /**
     * Creates the exception for a missing room profile.
     *
     * @param ColdRoomId the missing room profile identifier
     */
    public ColdRoomNotFoundException(Long ColdRoomId) {
        super("room_PROFILE_NOT_FOUND",
                "room profile with id %s was not found".formatted(ColdRoomId));
    }
}
