package com.coldchain.storage.platform.u20241g022.Rooms.domain.exceptions;

import com.coldchain.storage.platform.u20241g022.shared.domain.exceptions.DomainException;


public class AbruptroomDegradationChangeException extends DomainException {

    /**
     * Creates the exception for a future observation date.
     *
     * @param storedRate the rejected observation date and time
     * @param incomingRate the rejected observation date and time
     */
    public AbruptroomDegradationChangeException(double storedRate, double incomingRate) {
        super("Amount es mayor a 0.00",
                "amount es mayor a 0.00"
                        .formatted(storedRate, incomingRate));
    }
}
