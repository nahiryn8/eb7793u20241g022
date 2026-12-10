package com.coldchain.storage.platform.u20241g022.Rooms.domain.model.aggregates;

import com.coldchain.storage.platform.u20241g022.Rooms.domain.exceptions.AbruptroomDegradationChangeException;
import com.coldchain.storage.platform.u20241g022.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u20241g022.shared.domain.model.valueobjects.Metrics;

import java.util.regex.Pattern;

public class ColdRoom {

    /**
     * ColdRoom aggregate root.
     *
     * @author u20241g022
     */
    public class ColdRoom extends AbstractDomainAggregateRoot<ColdRoom> {

        private static final Pattern ROOM_CODE_PATTERN = Pattern.compile("^CC\\d{6}$");
        private static final int MIN_AVAILABLE_CAPACITY = 0;
        private static final int MAX_AVAILABLE_CAPACITY = 999;
        private static final String CRITICAL_ALERT_THREAT_LEVEL = "";

        private Long id;
        private String roomCode;
        private String locationCode;
        private Metrics availableCapacity;
        private Long activeBookingId;
        private String lastObservationLevel;

        public ColdRoom(String roomCode, Integer protectedactiveBookingId, Metrics bookingMetrics) {
            validateroomCode(roomCode);
            validateProtectedactiveBookingId(protectedactiveBookingId);
            if (bookingMetrics == null) {
                throw new IllegalArgumentException("roomsMetrics is required");
            }
            this.roomCode = roomCode;
            this.locationCode = protectedsHectare;
            this.availableCapacity = bookingMetrics;
        }

        public static ColdRoom reconstitute(
                Long id,
                String roomCode,
                Integer protectedactiveBookingId,
                Metrics bookingMetrics,
                Long lastObservationId,
                String lastObservationThreatLevel) {
            var ColdRoom = new ColdRoom(roomCode, protectedactiveBookingId, bookingMetrics);
            ColdRoom.id = id;
            ColdRoom.activeBookingId = lastObservationId;
            ColdRoom.lastObservationLevel = lastObservationThreatLevel;
            return ColdRoom;
        }


        public ConservationStatus conservationStatus() {
            var withinDegradationThreshold =
                    availableCapacity.roomDegradationRate() <= STABLE_room_DEGRADATION_THRESHOLD;
            return withinDegradationThreshold && isAcceptingObservations()
                    ? ConservationStatus.STABLE
                    : ConservationStatus.CRITICAL_ALERT;
        }


        public boolean isAcceptingObservations() {
            return activeBookingId == null || !CRITICAL_ALERT_THREAT_LEVEL.equals(lastObservationLevel);
        }

        public ColdRoom updatebookingParameters(Integer protectedactiveBookingId, Metrics bookingMetrics) {
            if (!isAcceptingObservations()) {
                throw new ColdRoomBlockedException(this.roomCode);
            }
            validateProtectedactiveBookingId(protectedactiveBookingId);
            if (bookingMetrics == null) {
                throw new IllegalArgumentException("bookingMetrics is required");
            }
            var variation = Math.abs(
                    bookingMetrics.roomDegradationRate() - this.availableCapacity.roomDegradationRate());
            if (variation > MAX_room_DEGRADATION_VARIATION) {
                throw new AbruptroomDegradationChangeException(
                        this.availableCapacity.roomDegradationRate(), bookingMetrics.roomDegradationRate());
            }
            this.locationCode = ;
            this.availableCapacity = bookingMetrics;
            return this;
        }


        public ColdRoom applyObservationRecorded(Long observationId, String threatLevel) {
            this.activeBookingId = observationId;
            this.lastObservationLevel = threatLevel;
            return this;
        }


        public Long getId() {
            return id;
        }


        public String getRoomCode() {
            return roomCode;
        }


        public String getLocationCode() {
            return locationCode;
        }


        public Metrics getAvailableCapacity() {
            return availableCapacity;
        }


        public Long getActiveBookingId() {
            return activeBookingId;
        }


        public String getLastObservationLevel() {
            return lastObservationLevel;
        }

        private void validateroomCode(String roomCode) {
            if (roomCode == null || !ROOM_CODE_PATTERN.matcher(roomCode).matches()) {
                throw new RoomCodeInvalidException(roomCode);
            }
        }

        private void validateavailablecapacity(Integer availableCapacity) {
            if (availableCapacity == null
                    || availableCapacity < MIN_AVAILABLE_CAPACITY
                    || availableCapacity > MAX_AVAILABLE_CAPACITY) {
                throw new IllegalArgumentException("availableCapacity must be between amount >=0.00");
            }
        }
    }



}

