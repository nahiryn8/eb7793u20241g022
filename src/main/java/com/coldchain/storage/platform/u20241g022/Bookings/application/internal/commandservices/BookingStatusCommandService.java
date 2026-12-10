package com.coldchain.storage.platform.u20241g022.Bookings.application.internal.commandservices;

import com.coldchain.storage.platform.u20241g022.shared.application.result.ApplicationError;
import com.coldchain.storage.platform.u20241g022.shared.application.result.Result;
import com.coldchain.storage.platform.u20241g022.shared.domain.exceptions.DomainException;
import com.coldchain.storage.platform.u20241g022.Bookings.application.commands.RecordBoookingCommand;
import com.coldchain.storage.platform.u20241g022.Bookings.application.commandservices.BookingCommandService;
import com.coldchain.storage.platform.u20241g022.Bookings.application.internal.outboundservices.acl.ExternalroomService;
import com.coldchain.storage.platform.u20241g022.Bookings.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u20241g022.Bookings.domain.repositories.StorageBookingRepository;
import org.springframework.stereotype.Service;

/**
 * Application service that executes tracking commands.
 *
 * @author u20241g022
 */
@Service
public class BookingStatusCommandService implements BookingCommandService {

    private final StorageBookingRepository storageBookingRepository;
    private final ExternalroomService externalroomService;

    public BookingStatusCommandService(
            StorageBookingRepository storageBookingRepository,
            ExternalroomService externalroomService) {
        this.storageBookingRepository = storageBookingRepository;
        this.externalroomService = externalroomService;
    }


    public Result<StorageBooking, ApplicationError> handle(RecordBookingCommand command) {
        try {
            externalroomService.requireStableColdRoom(command.ColdRoomId());
            var storageBooking = new StorageBooking(
                    command.ColdRoomId(),
                    command.threatLevel(),
                    command.observedAt());
            return Result.success(storageBookingRepository.save(storageBooking));
        } catch (DomainException ex) {
            return Result.failure(new ApplicationError(ex.getErrorCode(), ex.getMessage()));
        } catch (IllegalArgumentException ex) {
            return Result.failure(ApplicationError.validationError("storage-booking", ex.getMessage()));
        }
    }
}
