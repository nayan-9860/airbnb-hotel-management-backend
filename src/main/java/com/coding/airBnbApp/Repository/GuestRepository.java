package com.coding.airBnbApp.Repository;

import com.coding.airBnbApp.Entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepository extends JpaRepository<Guest, Long> {

}
