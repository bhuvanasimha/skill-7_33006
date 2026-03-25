package com.klef.fsad.skill07.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.skill07.model.Course;
import com.klef.fsad.skill07.service.CourseService;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService service;

    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course course) {
        return ResponseEntity.status(201).body(service.addCourse(course));
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        return ResponseEntity.ok(service.getAllCourses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourse(@PathVariable Long id) {
        return service.getCourseById(id)
                .map(course -> ResponseEntity.ok(course))
                .orElseThrow(() -> new RuntimeException("Course not found"));    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        Course updated = service.updateCourse(id, course);
        if (updated != null)
            return ResponseEntity.ok(updated);
        return ResponseEntity.status(404).body("Course not found");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id) {
        if (service.deleteCourse(id))
            return ResponseEntity.ok("Deleted successfully");
        return ResponseEntity.status(404).body("Course not found");
    }

    @GetMapping("/search")
    public ResponseEntity<List<CourseService>> search(@RequestParam String title) {
        return ResponseEntity.ok(service.searchByTitle(title));
    }
}