package com.coding.airBnbApp.Service;

import com.coding.airBnbApp.Dto.BookingDto;
import com.coding.airBnbApp.Dto.BookingRequestDto;
import com.coding.airBnbApp.Dto.GuestDto;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface BookingService {

  BookingDto initialiseBooking(BookingRequestDto bookingRequest);

  BookingDto addGuests(Long bookingId, List<GuestDto> guestDtolist);

}
