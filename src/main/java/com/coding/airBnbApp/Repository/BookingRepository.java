package com.coding.airBnbApp.Repository;

import com.coding.airBnbApp.Entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking , Long> {


}
