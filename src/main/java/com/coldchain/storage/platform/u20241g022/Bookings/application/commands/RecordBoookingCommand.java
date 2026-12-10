package com.coldchain.storage.platform.u20241g022.Bookings.application.commands;

import com.coldchain.storage.platform.u20241g022.Bookings.domain.model.valueobjects.bookingStatus;

import java.time.LocalDateTime;


public record RecordBoookingCommand(
        Long ColdRoomId,
        String BookingDnaTag,
        ThreatLevel threatLevel,
        LocalDateTime observedAt) {
}
