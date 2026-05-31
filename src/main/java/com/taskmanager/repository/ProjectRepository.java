package com.taskmanager.repository;

import com.taskmanager.entity.Project;
import com.taskmanager.entity.ProjectStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    Page<Project> findByOwnerId(Long ownerId, Pageable pageable);

    @Query("""
            SELECT DISTINCT p FROM Project p
            LEFT JOIN p.members m
            WHERE p.owner.id = :userId OR m.id = :userId
            ORDER BY p.updatedAt DESC
            """)
    Page<Project> findAllAccessibleByUser(@Param("userId") Long userId, Pageable pageable);

    @Query("""
            SELECT DISTINCT p FROM Project p
            LEFT JOIN p.members m
            WHERE (p.owner.id = :userId OR m.id = :userId)
              AND p.status = :status
            """)
    List<Project> findAccessibleByUserAndStatus(@Param("userId") Long userId,
                                                @Param("status") ProjectStatus status);

    @Query("""
            SELECT COUNT(p) > 0 FROM Project p
            LEFT JOIN p.members m
            WHERE p.id = :projectId AND (p.owner.id = :userId OR m.id = :userId)
            """)
    boolean isUserMember(@Param("projectId") Long projectId, @Param("userId") Long userId);

    Optional<Project> findByIdAndOwnerId(Long id, Long ownerId);
}