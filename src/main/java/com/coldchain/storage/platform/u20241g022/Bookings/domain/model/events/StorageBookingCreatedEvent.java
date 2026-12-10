package com.coldchain.storage.platform.u20241g022.Bookings.domain.model.events;

import java.time.LocalDateTime;

public record StorageBookingCreatedEvent(
    Long ColdRoomId,
    Long observationId,
    StorageCapacity requestedCapacity,
    LocalDateTime observedAt) {
    }

