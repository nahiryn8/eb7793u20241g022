package com.coldchain.storage.platform.u20241g022.Rooms.infrastructure.persistence.jpa.assemblers;

import com.coldchain.storage.platform.u20241g022.Rooms.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u20241g022.Rooms.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;
import com.coldchain.storage.platform.u20241g022.Rooms.shared.domain.model.valueobjects.Metrics;
import com.coldchain.storage.platform.u20241g022.Rooms.shared.infrastructure.persistence.jpa.embeddables.MetricsPersistenceEmbeddable;

/**
 * Static assembler between the room profile domain and persistence representations.
 *
 * @author u20241g022
 */
public final class ColdRoomPersistenceAssembler {

    private ColdRoomPersistenceAssembler() {
    }

    /**
     * Transforms a persistence entity into its domain aggregate representation.
     *
     * @param entity the persistence entity
     * @return the domain aggregate
     */
    public static ColdRoom toDomainFromPersistence(ColdRoomPersistenceEntity entity) {
        if (entity == null) {
            return null;
        }
        var embeddedMetrics = entity.getbookingMetrics();
        var bookingMetrics = embeddedMetrics == null
                ? new Metrics(0.0, 0.0)
                : new Metrics(embeddedMetrics.getSpeciesRichnessIndex(), embeddedMetrics.getroomDegradationRate());
        return ColdRoom.reconstitute(
                entity.getId(),
                entity.getroomCode(),
                entity.getProtectedactiveBookingId(),
                bookingMetrics,
                entity.getLastObservationId(),
                entity.getLastObservationThreatLevel());
    }

    /**
     * Transforms a domain aggregate into a new persistence entity representation.
     *
     * @param ColdRoom the domain aggregate
     * @return the persistence entity
     */
    public static ColdRoomPersistenceEntity toPersistenceFromDomain(ColdRoom ColdRoom) {
        if (ColdRoom == null) {
            return null;
        }
        var entity = new ColdRoomPersistenceEntity();
        if (ColdRoom.getId() != null) {
            entity.setId(ColdRoom.getId());
            entity.setVersion(0L);
        }
        copyTo(ColdRoom, entity);
        return entity;
    }

    /**
     * Copies the aggregate state into an already managed persistence entity, preserving the
     * optimistic locking version loaded from the database.
     *
     * @param ColdRoom the domain aggregate
     * @param entity           the managed persistence entity
     * @return the updated persistence entity
     */
    public static ColdRoomPersistenceEntity toPersistenceFromDomain(
            ColdRoom ColdRoom,
            ColdRoomPersistenceEntity entity) {
        copyTo(ColdRoom, entity);
        return entity;
    }

    private static void copyTo(ColdRoom ColdRoom, ColdRoomPersistenceEntity entity) {
        entity.setroomCode(ColdRoom.getroomCode());
        entity.setProtectedactiveBookingId(ColdRoom.getProtectedactiveBookingId());
        var bookingMetrics = ColdRoom.getbookingMetrics();
        entity.setbookingMetrics(new MetricsPersistenceEmbeddable(
                bookingMetrics.speciesRichnessIndex(),
                bookingMetrics.roomDegradationRate()));
        entity.setLastObservationId(ColdRoom.getLastObservationId());
        entity.setLastObservationThreatLevel(ColdRoom.getLastObservationThreatLevel());
    }
}
