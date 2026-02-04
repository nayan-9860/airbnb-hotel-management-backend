package com.coding.airBnbApp.Service;

import com.coding.airBnbApp.Dto.BookingDto;
import com.coding.airBnbApp.Dto.BookingRequestDto;
import com.coding.airBnbApp.Dto.GuestDto;
import com.coding.airBnbApp.Entity.*;
import com.coding.airBnbApp.Entity.Enums.BookingStaus;
import com.coding.airBnbApp.Exception.ResourceNotFoundException;
import com.coding.airBnbApp.Exception.UnAuthorizedException;
import com.coding.airBnbApp.Repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService{
    private final GuestRepository guestRepository;
    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;
    private final BookingRepository bookingRepository;
    private final InventoryRepository inventoryRepository;

    private final ModelMapper modelMapper;


    @Override
    @Transactional
    public BookingDto initialiseBooking(BookingRequestDto bookingRequest) {

        log.info("initialising booking for hotel : {}, room: {}, date {}--{}" ,bookingRequest.getHotelId(),
                bookingRequest.getRoomId(),bookingRequest.getCheckInDate(),bookingRequest.getCheckOutDate());

        Hotel hotel = hotelRepository
                .findById(bookingRequest.getHotelId())
                .orElseThrow(() -> new ResourceNotFoundException("hotel are not found with id : " + bookingRequest.getHotelId()));


        Room room = roomRepository
                .findById(bookingRequest.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("hotel was not found with this id : " + bookingRequest.getRoomId()));

        List<Inventory> inventoryList = inventoryRepository.findAndLockAvailableInventory(room.getId(),
                bookingRequest.getCheckInDate(),bookingRequest.getCheckOutDate(),bookingRequest.getRoomsCount());

        long daysCount = ChronoUnit.DAYS.between(bookingRequest.getCheckInDate() , bookingRequest.getCheckOutDate()) + 1;

        if(inventoryList.size() != daysCount) {
            throw new IllegalStateException("room is not available");
        }

        //reserve the room/update the book count of inventories

        for(Inventory inventory: inventoryList){
           inventory.setReservedCount(inventory.getReservedCount() + bookingRequest.getRoomsCount());
        }

        inventoryRepository.saveAll(inventoryList);

        //TODO calculate dynamic amount

        Booking booking = Booking.builder()
                .bookingStaus(BookingStaus.RESERVED)
                .hotel(hotel)
                .room(room)
                .checkInDate(bookingRequest.getCheckInDate())
                .checkOutDate(bookingRequest.getCheckOutDate())
                .user(getCurrentUser())
                .roomsCount(bookingRequest.getRoomsCount())
                .amount(BigDecimal.TEN)
                .build();

        booking = bookingRepository.save(booking);
        return modelMapper.map(booking , BookingDto.class);
    }

    @Override
    @Transactional
    public BookingDto addGuests(Long bookingId, List<GuestDto> guestDtolist) {
        log.info("Adding guests for booking with id : {}" + bookingId);

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("booking not found with id : " + bookingId));

        User user = getCurrentUser();

        if(!user.equals(booking.getUser())){
           throw new UnAuthorizedException("booking does not belong to this user with id : " + user.getId());
        }

        if(hasBookingExpired(booking)){
            throw new IllegalStateException("booking has already expired");
        }

        if(booking.getBookingStaus() != BookingStaus.RESERVED){
            throw new IllegalStateException("booking is not under reserved State , you cannot add guests");
        }

        for(GuestDto guestDto : guestDtolist){
            Guest guest = modelMapper.map(guestDto , Guest.class);
            guest.setUser(user);
            guest = guestRepository.save(guest);

            booking.getGuests().add(guest);
        }
        booking.setBookingStaus(BookingStaus.GUESTS_ADDED);

        booking = bookingRepository.save(booking);

        return modelMapper.map(booking , BookingDto.class);
    }

    public boolean hasBookingExpired(Booking booking){
        return booking.getCreatedAt().plusMinutes(10).isBefore(LocalDateTime.now());
    }

    public User getCurrentUser(){

        return (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }


}
