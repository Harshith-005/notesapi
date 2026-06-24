package com.harshith.notesapi.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserDto {

    Long id;
    String title;
    String content;
    LocalDateTime updatedAt;

}
