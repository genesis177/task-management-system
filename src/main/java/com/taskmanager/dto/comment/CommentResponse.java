package com.taskmanager.dto.comment;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class CommentResponse {

    private Long id;
    private String content;
    private Long taskId;
    private AuthorSummary author;
    private Long parentId;
    private List<CommentResponse> replies;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    public static class AuthorSummary {
        private Long id;
        private String username;
        private String fullName;
    }
}