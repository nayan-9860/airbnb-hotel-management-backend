package com.coding.airBnbApp.Repository;

import com.coding.airBnbApp.Entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;


public interface RoomRepository extends JpaRepository<Room, Long> {
}
