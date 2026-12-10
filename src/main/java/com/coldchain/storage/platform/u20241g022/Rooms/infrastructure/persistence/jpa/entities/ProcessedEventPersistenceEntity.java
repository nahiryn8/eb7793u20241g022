package com.coldchain.storage.platform.u20241g022.Rooms.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u20241g022.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA persistence entity for the event control table that guarantees idempotent consumption of
 * distributed domain events.
 *
 * @author u20241g022
 */

public class ProcessedEventPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "observation_id", nullable = false, unique = true)
    private Long observationId;

    public ProcessedEventPersistenceEntity(Long observationId) {
        this.observationId = observationId;
    }
}
