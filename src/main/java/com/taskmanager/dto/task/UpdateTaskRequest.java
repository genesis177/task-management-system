package com.taskmanager.dto.task;

import com.taskmanager.entity.Priority;
import com.taskmanager.entity.TaskStatus;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;

@Data
public class UpdateTaskRequest {

    @Size(max = 200)
    private String title;

    private String description;

    private TaskStatus status;

    private Priority priority;

    private Long assigneeId;

    private LocalDateTime dueDate;

    private Integer estimatedHours;

    private Integer actualHours;

    private Set<String> tags;
}