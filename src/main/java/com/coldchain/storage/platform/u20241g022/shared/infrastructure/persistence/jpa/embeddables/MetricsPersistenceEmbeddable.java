package com.coldchain.storage.platform.u20241g022.shared.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * JPA embeddable representation of the shared {@code Metrics} value object.
 *
 * @author u20241g022
 */
@Embeddable
@Getter
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
public class MetricsPersistenceEmbeddable {

    @Column(name = "species_richness_index", nullable = false)
    private Double speciesRichnessIndex;

    @Column(name = "room_degradation_rate", nullable = false)
    private Double roomDegradationRate;

    public MetricsPersistenceEmbeddable(Double speciesRichnessIndex, Double roomDegradationRate) {
        this.speciesRichnessIndex = speciesRichnessIndex;
        this.roomDegradationRate = roomDegradationRate;
    }
}
