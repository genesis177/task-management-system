package com.taskmanager.dto.project;

import com.taskmanager.entity.ProjectStatus;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

@Data
public class ProjectResponse {

    private Long id;
    private String name;
    private String description;
    private ProjectStatus status;
    private OwnerSummary owner;
    private LocalDate deadline;
    private int memberCount;
    private long totalTasks;
    private long completedTasks;
    private Map<String, Long> taskStatusSummary;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    public static class OwnerSummary {
        private Long id;
        private String username;
        private String fullName;
    }
}