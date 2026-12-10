package com.coldchain.storage.platform.u20241g022.Rooms.domain.exceptions;

import com.coldchain.storage.platform.u20241g022.Rooms.shared.domain.exceptions.DomainException;

/**
 * Domain exception raised when a room code does not match the strict IUCN pattern.
 *
 * @author u20241g022
 */
public class roomCodeInvalidException extends DomainException {

    /**
     * Creates the exception for an invalid room code.
     *
     * @param roomCode the invalid room code
     */
    public roomCodeInvalidException(String roomCode) {
        super("room_CODE_INVALID",
                "room code %s does not match the strict pattern IUCN-SAN-XXXXX".formatted(roomCode));
    }
}
