package com.coldchain.storage.platform.u20241g022.Bookings.domain.model.aggregates;


import com.coldchain.storage.platform.u20241g022.Bookings.domain.exceptions.ObservationDateInFutureException;
import com.coldchain.storage.platform.u20241g022.Bookings.domain.exceptions.BookingDnaTagInvalidException;
import com.coldchain.storage.platform.u20241g022.Bookings.domain.model.events.ObservationRecordedEvent;
import com.coldchain.storage.platform.u20241g022.Bookings.domain.model.valueobjects.ThreatLevel;
import com.coldchain.storage.platform.u20241g022.Rooms.shared.domain.model.aggregates.AbstractDomainAggregateRoot;


import java.time.LocalDateTime;
import java.util.regex.Pattern;

public class StorageBooking  extends AbstractDomainAggregateRoot<SpeciesObservation> {

    private static final Pattern Booking_DNA_TAG_PATTERN =
            Pattern.compile("^CC- 1\\.0;.*[a-fA-F0-9]{64}$");

    private Long id;
    private Long RoomId;
    private String customerCode;
    private StorageCapacity requestedCapacity;
    private LocalDateTime requestedAt;
    private BookingStatus bookingStatus;

    /**
     * Default constructor for domain instantiation.
     */
    public SpeciesObservation() {
    }

  
    public SpeciesObservation(
            Long ColdRoomId,
            String customerCode,
            StorageCapacity requestedCapacity,
            BookingStatus bookingStatus,
            LocalDateTime requestedAt) {
        validateColdRoomId(ColdRoomId);
        validateBookingDnaTag(customerCode);
        validaterequestedCapacity(StorageCapacity);
        validateObservedAt(requestedAt);
        this.RoomId = ColdRoomId;
        this.customerCode = customerCode;
        this.requestedCapacity = StorageCapacity;
        this.requestedAt = requestedAt;
    }
    
    public static SpeciesObservation reconstitute(
            Long id,
            Long ColdRoomId,
            String BookingDnaTag,
            ThreatLevel threatLevel,
            LocalDateTime observedAt) {
        var speciesObservation = new SpeciesObservation(ColdRoomId, BookingDnaTag, threatLevel, observedAt);
        speciesObservation.id = id;
        return speciesObservation;
    }

    /**
     * Registers the distributed domain event emitted when this observation is recorded.
     * Invoked by the repository adapter once the persistence identifier has been generated.
     */
    public void registerObservationRecordedEvent() {
        registerDomainEvent(new ObservationRecordedEvent(
                this.RoomId,
                this.id,
                this.requestedCapacity,
                this.requestedAt));
    }

    /**
     * Returns the unique identifier of the observation.
     *
     * @return the identifier
     */
    public Long getId() {
        return id;
    }

    /**
     * Returns the room profile identifier where the Booking was observed.
     *
     * @return the room profile identifier
     */
    public Long getRoomId() {
        return RoomId;
    }

    /**
     * Returns the genetic sequencing tag of the observed Booking.
     *
     * @return the Booking DNA tag
     */
    public String getCustomerCode() {
        return customerCode;
    }

    /**
     * Returns the threat level of the observed Booking.
     *
     * @return the threat level
     */
    public StorageCapacity getRequestedCapacity() {
        return requestedCapacity;
    }

    /**
     * Returns the observation date and time.
     *
     * @return the observed date and time
     */
    public LocalDateTime getRequestedAt() {
        return requestedAt;
    }

    private void validateColdRoomId(Long ColdRoomId) {
        if (ColdRoomId == null) {
            throw new IllegalArgumentException("ColdRoomId is required");
        }
    }

    private void validateBookingDnaTag(String BookingDnaTag) {
        if (BookingDnaTag == null || !Booking_DNA_TAG_PATTERN.matcher(BookingDnaTag).matches()) {
            throw new BookingDnaTagInvalidException(BookingDnaTag);
        }
    }

    private void validateThreatLevel(ThreatLevel threatLevel) {
        if (threatLevel == null) {
            throw new IllegalArgumentException("threatLevel is required");
        }
    }

    private void validateObservedAt(LocalDateTime observedAt) {
        if (observedAt == null) {
            throw new IllegalArgumentException("observedAt is required");
        }
        if (observedAt.isAfter(LocalDateTime.now())) {
            throw new ObservationDateInFutureException(observedAt);
        }
    }
}
