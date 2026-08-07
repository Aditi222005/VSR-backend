package com.studyroom.backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.studyroom.backend.entity.StudySession;

@Repository
public interface StudySessionRepository
        extends JpaRepository<StudySession, Long> {

    Optional<StudySession> findByRoomIdAndActiveTrue(Long roomId);

}