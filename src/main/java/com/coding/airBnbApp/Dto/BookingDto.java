package com.coding.airBnbApp.Dto;


import com.coding.airBnbApp.Entity.Enums.BookingStaus;
import com.coding.airBnbApp.Entity.Hotel;
import com.coding.airBnbApp.Entity.Room;
import com.coding.airBnbApp.Entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BookingDto {

    private Long Id;
    private Room room;
    private Hotel hotel;
    private User user;
    private Integer roomsCount;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private BookingStaus bookingStaus;
    private Set<GuestDto> guests;

}
