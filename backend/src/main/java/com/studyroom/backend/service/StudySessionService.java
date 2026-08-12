package com.studyroom.backend.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.studyroom.backend.entity.Room;
import com.studyroom.backend.entity.StudySession;
import com.studyroom.backend.repository.StudySessionRepository;

@Service
public class StudySessionService {

    private final StudySessionRepository studySessionRepository;

    public StudySessionService(
            StudySessionRepository studySessionRepository) {

        this.studySessionRepository = studySessionRepository;
    }

    public StudySession getOrCreateSession(Room room) {

        System.out.println("===== STUDY SESSION SERVICE =====");
        System.out.println("Room ID: " + room.getId());

        return studySessionRepository
                .findByRoomIdAndActiveTrue(room.getId())
                .orElseGet(() -> {

                    System.out.println("No active session found.");
                    System.out.println("Creating new study session...");

                    StudySession session = new StudySession();
                    session.setRoom(room);

                    StudySession saved = studySessionRepository.save(session);

                    System.out.println("Saved study session with ID: " + saved.getId());

                    return saved;
                });
    }

    public void endSession(Room room) {

        System.out.println("END SESSION CALLED");

        StudySession session =
                studySessionRepository
                        .findByRoomIdAndActiveTrue(room.getId())
                        .orElse(null);

        System.out.println("Found session = " + session);

        if (session == null) {
            return;
        }

        session.setActive(false);
        session.setEndedAt(LocalDateTime.now());

        studySessionRepository.saveAndFlush(session);

        System.out.println("Session updated");
    }

	public void save(StudySession session) {
		// TODO Auto-generated method stub
		
	}
	public StudySession getActiveSession(Room room) {

	    return studySessionRepository
	            .findByRoomIdAndActiveTrue(room.getId())
	            .orElse(null);
	}

}