package com.coldchain.storage.platform.u20241g022.shared.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * JPA embeddable representation of the shared {@code Metrics} value object.
 *
 * @author u201621873
 */
@Embeddable
@Getter
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
public class MetricsPersistenceEmbeddable {

    @Column(name = "species_richness_index", nullable = false)
    private Double speciesRichnessIndex;

    @Column(name = "habitat_degradation_rate", nullable = false)
    private Double habitatDegradationRate;

    public MetricsPersistenceEmbeddable(Double speciesRichnessIndex, Double habitatDegradationRate) {
        this.speciesRichnessIndex = speciesRichnessIndex;
        this.habitatDegradationRate = habitatDegradationRate;
    }
}
