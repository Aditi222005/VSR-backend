package com.studyroom.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studyroom.backend.entity.Room;
import com.studyroom.backend.util.RoomType;

public interface RoomRepository extends JpaRepository<Room, Long>{

	List<Room> findByRoomTypeAndActiveTrue(RoomType public1);

}
