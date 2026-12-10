package com.coldchain.storage.platform.u20241g022.Bookings.domain.model.valueobjects;

/**
 * Enumeration representing the runtime Rooms viability state of a biodiversity room.
 *
 * <p>This value is calculated as a domain invariant and is never persisted.</p>
 *
 * @author u20241g022
 */
public enum bookingStatus {

    PENDING,
    COMPLETED,
    CANCELED,
    REJECTED
}
