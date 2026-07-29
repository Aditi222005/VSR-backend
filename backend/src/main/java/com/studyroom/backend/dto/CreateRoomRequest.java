package com.studyroom.backend.dto;

public record CreateRoomRequest(String name,String description,boolean musicEnabled,int capacity) {

}
