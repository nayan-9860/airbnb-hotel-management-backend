package com.coding.airBnbApp.Controller;

import com.coding.airBnbApp.Dto.BookingDto;
import com.coding.airBnbApp.Dto.BookingRequestDto;
import com.coding.airBnbApp.Dto.GuestDto;
import com.coding.airBnbApp.Service.BookingService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bookings")
public class HotelBookingController {

    private final BookingService bookingService;

    @PostMapping("/")
    public ResponseEntity<BookingDto> initialiseBooking(@RequestBody BookingRequestDto bookingRequest){
        return ResponseEntity.ok(bookingService.initialiseBooking(bookingRequest));

    }

    @PostMapping("/{bookingId}/addGuests")
    public ResponseEntity<BookingDto> addGuests(@PathVariable Long bookingId ,
                                                @RequestBody List<GuestDto> guestDtolist){
        return ResponseEntity.ok(bookingService.addGuests(bookingId , guestDtolist));

    }
}
