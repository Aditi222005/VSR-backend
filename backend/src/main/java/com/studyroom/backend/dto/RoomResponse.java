package com.studyroom.backend.dto;

import com.studyroom.backend.util.RoomType;

public record RoomResponse(Long id,String name,String description,RoomType roomType,boolean musicEnabled,int capacity,boolean active) {

}
