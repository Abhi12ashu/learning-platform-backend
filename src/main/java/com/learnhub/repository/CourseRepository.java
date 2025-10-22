package com.learnhub.repository;

import com.learnhub.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    
    List<Course> findByIsPublishedTrue();
    List<Course> findByCategoryId(Long categoryId);
    List<Course> findByInstructorId(Long instructorId);
    List<Course> findByDifficulty(String difficulty);
    
    @Query("SELECT c FROM Course c WHERE c.isPublished = true AND (LOWER(c.title) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(c.description) LIKE LOWER(CONCAT('%', :query, '%')))")
    List<Course> searchPublishedCourses(String query);
    
    List<Course> findByIsPublishedTrueOrderByCreatedAtDesc();
    List<Course> findByIsPublishedTrueOrderByRatingDesc();
}