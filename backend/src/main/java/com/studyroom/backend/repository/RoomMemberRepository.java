package com.studyroom.backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studyroom.backend.entity.RoomMember;

public interface RoomMemberRepository
        extends JpaRepository<RoomMember, Long> {

    Optional<RoomMember> findByRoomIdAndUserId(
            Long roomId,
            Long userId
    );

    long countByRoomIdAndActiveTrue(Long roomId);

	List<RoomMember> findByRoomIdAndActiveTrue(Long id);
}