package com.coldchain.storage.platform.u20241g022.Rooms.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u20241g022.shared.infrastructure.persistence.jpa.embeddables.MetricsPersistenceEmbeddable;
import com.coldchain.storage.platform.u20241g022.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;

/**
 * JPA persistence entity for rooms room profiles.
 *
 * <p>Holds an optimistic locking version attribute used to prevent telemetry collisions under
 * concurrent access. The calculated conservation status is intentionally not persisted.</p>
 *
 * @author u20241g022
 */

public class ColdRoomPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "room_code", nullable = false, unique = true)
    private String roomCode;

    @Column(name = "protected_activeBookingId", nullable = false)
    private Integer protectedactiveBookingId;

    @Embedded
    private MetricsPersistenceEmbeddable bookingMetrics;

    @Column(name = "last_observation_id")
    private Long lastObservationId;

    @Column(name = "last_observation_threat_level")
    private String lastObservationThreatLevel;

    @Version
    @Column(name = "version")
    private Long version;
}
