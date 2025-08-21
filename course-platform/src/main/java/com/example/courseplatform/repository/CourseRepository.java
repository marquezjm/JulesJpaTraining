package com.example.courseplatform.repository;

import com.example.courseplatform.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {

    @Query("SELECT c FROM Course c " +
           "LEFT JOIN FETCH c.modules m " +
           "LEFT JOIN FETCH m.topics t " +
           "LEFT JOIN FETCH t.downloadables " +
           "WHERE c.id = :id")
    Optional<Course> findByIdWithDetails(@Param("id") Long id);
}
