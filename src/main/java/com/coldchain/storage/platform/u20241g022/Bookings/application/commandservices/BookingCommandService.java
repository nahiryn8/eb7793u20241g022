package com.coldchain.storage.platform.u20241g022.Bookings.application.commandservices;

import com.coldchain.storage.platform.u20241g022.Bookings.domain.model.valueobjects.bookingStatus;
import com.coldchain.storage.platform.u20241g022.shared.application.result.ApplicationError;
import com.coldchain.storage.platform.u20241g022.shared.application.result.Result;
import com.coldchain.storage.platform.u20241g022.Bookings.application.commands.RecordBoookingCommand;
import com.coldchain.storage.platform.u20241g022.Bookings.domain.model.aggregates.StorageBooking;

/**
 * Application command service for the tracking bounded context.
 *
 * @author u20241g022
 */
public interface BookingCommandService {

    Result<bookingStatus, ApplicationError> handle(RecordBookingCommand command);
}
