package com.example.taskmanager.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Data
public class TaskDto {
    private Long id;

    @NotBlank
    private String title;

    private String description;

    private LocalDateTime dueDate;

    private boolean completed;
}
