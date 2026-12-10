package com.coldchain.storage.platform.u20241g022.Bookings.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u20241g022.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.coldchain.storage.platform.u20241g022.Bookings.domain.model.valueobjects.bookingStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * JPA persistence entity for species observations.
 *
 * @author u20241g022
 */

public class SpeciesObservationPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "room_profile_id", nullable = false)
    private Long ColdRoomId;

    @Column(name = "Booking_dna_tag", nullable = false, length = 512)
    private String BookingDnaTag;

    @Enumerated(EnumType.STRING)
    @Column(name = "threat_level", nullable = false)
    private bookingStatus bookingStatus;

    @Column(name = "observed_at", nullable = false)
    private LocalDateTime observedAt;
}
