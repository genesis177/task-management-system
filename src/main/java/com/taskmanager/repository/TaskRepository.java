package com.taskmanager.repository;

import com.taskmanager.entity.Priority;
import com.taskmanager.entity.Task;
import com.taskmanager.entity.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long>,
        JpaSpecificationExecutor<Task> {

    Page<Task> findByProjectId(Long projectId, Pageable pageable);

    Page<Task> findByAssigneeId(Long assigneeId, Pageable pageable);

    List<Task> findByProjectIdAndStatus(Long projectId, TaskStatus status);

    List<Task> findByAssigneeIdAndStatus(Long assigneeId, TaskStatus status);

    @Query("""
            SELECT t FROM Task t
            WHERE t.project.id = :projectId
              AND t.status != 'DONE'
              AND t.status != 'CANCELLED'
              AND t.dueDate < :threshold
            ORDER BY t.dueDate ASC
            """)
    List<Task> findOverdueTasks(@Param("projectId") Long projectId,
                                @Param("threshold") LocalDateTime threshold);

    @Query("""
            SELECT t FROM Task t
            WHERE t.assignee.id = :userId
              AND t.status != 'DONE'
              AND t.status != 'CANCELLED'
              AND t.dueDate BETWEEN :now AND :deadline
            ORDER BY t.dueDate ASC
            """)
    List<Task> findTasksDueSoon(@Param("userId") Long userId,
                                @Param("now") LocalDateTime now,
                                @Param("deadline") LocalDateTime deadline);

    @Query("""
            SELECT t.status, COUNT(t) FROM Task t
            WHERE t.project.id = :projectId
            GROUP BY t.status
            """)
    List<Object[]> countByStatusForProject(@Param("projectId") Long projectId);

    @Query("""
            SELECT t.priority, COUNT(t) FROM Task t
            WHERE t.project.id = :projectId
              AND t.status != 'DONE'
            GROUP BY t.priority
            """)
    List<Object[]> countByPriorityForProject(@Param("projectId") Long projectId);

    @Query("""
            SELECT t FROM Task t
            WHERE t.project.id = :projectId
              AND (:status IS NULL OR t.status = :status)
              AND (:priority IS NULL OR t.priority = :priority)
              AND (:assigneeId IS NULL OR t.assignee.id = :assigneeId)
              AND (:keyword IS NULL OR LOWER(t.title) LIKE LOWER(CONCAT('%', :keyword, '%')))
            """)
    Page<Task> searchTasks(
            @Param("projectId") Long projectId,
            @Param("status") TaskStatus status,
            @Param("priority") Priority priority,
            @Param("assigneeId") Long assigneeId,
            @Param("keyword") String keyword,
            Pageable pageable);
}