package com.coldchain.storage.platform.u20241g022.shared.domain.model.valueobjects;

/**
 * Immutable value object holding the booking metrics of a rooms room.
 *
 * <p>Lives in the {@code shared} bounded context so it can be reused or extended by any other
 * bounded context. It enforces the biological ranges defined by IUCN:</p>
 *
 * <ul>
 *     <li>{@code speciesRichnessIndex} must be between 0.0 and 100.0</li>
 *     <li>{@code roomDegradationRate} must be between 0.0 and 1.0</li>
 * </ul>
 *
 * @param speciesRichnessIndex   species richness index of the room
 * @param roomDegradationRate room degradation rate of the room
 * @author u20241g022
 */
public record Metrics(double speciesRichnessIndex, double roomDegradationRate) {

    /**
     * Canonical constructor that validates the biological ranges of the metrics.
     */
    public Metrics {
        if (speciesRichnessIndex < 0.0 || speciesRichnessIndex > 100.0) {
            throw new IllegalArgumentException("speciesRichnessIndex must be between 0.0 and 100.0");
        }
        if (roomDegradationRate < 0.0 || roomDegradationRate > 1.0) {
            throw new IllegalArgumentException("roomDegradationRate must be between 0.0 and 1.0");
        }
    }
}
