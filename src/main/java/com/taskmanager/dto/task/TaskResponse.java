package com.taskmanager.dto.task;

import com.taskmanager.entity.Priority;
import com.taskmanager.entity.TaskStatus;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;

@Data
public class TaskResponse {

    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private Priority priority;
    private Long projectId;
    private String projectName;
    private UserSummary assignee;
    private UserSummary reporter;
    private LocalDateTime dueDate;
    private Integer estimatedHours;
    private Integer actualHours;
    private Set<String> tags;
    private long commentCount;
    private boolean overdue;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    public static class UserSummary {
        private Long id;
        private String username;
        private String fullName;
        private String email;
    }
}