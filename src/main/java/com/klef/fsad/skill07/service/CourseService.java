package com.klef.fsad.skill07.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.skill07.model.Course;
import com.klef.fsad.skill07.repository.CourseRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repo;

    public Course addCourse(Course course) {
        return repo.save(course);
    }

    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        return Optional.empty();
    }

    public Course updateCourse(Long id, Course newCourse) {
        return repo.findById(id).map(course -> {
            course.setCourseId(newCourse.getCourseId());
            course.setTitle(newCourse.getTitle());
            course.setDuration(newCourse.getDuration());
            course.setFee(newCourse.getFee());
            return repo.save(course);
        }).orElse(null);
    }

    private void setCourseId(Object courseId) {
		// TODO Auto-generated method stub
		
	}

	private void searchByTitle(Object title) {
		// TODO Auto-generated method stub
		
	}

	private void setDuration(Object duration) {
		// TODO Auto-generated method stub
		
	}

	private void setFee(Object fee) {
		// TODO Auto-generated method stub
		
	}

	public boolean deleteCourse(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    public List<CourseService> searchByTitle(String title) {
        return repo.findByTitleContaining(title);
    }
}