package com.klef.fsad.skill07.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.fsad.skill07.model.Course;
import com.klef.fsad.skill07.service.CourseService;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<CourseService> findByTitleContaining(String title);

	Course save(Course course);
}