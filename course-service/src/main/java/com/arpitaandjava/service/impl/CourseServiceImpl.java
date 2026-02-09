package com.arpitaandjava.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.arpitaandjava.Repository.CourseRepository;
import com.arpitaandjava.entity.Course;
import com.arpitaandjava.service.CourseService;

@Service
public class CourseServiceImpl implements CourseService {
	
	
	@Autowired
    private CourseRepository repo;

    @Override
    public Course saveCourse(Course course) {
        return repo.save(course);
    }

    @Override
    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    @Override
    public Course getCourseById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    @Override
    public Course updateCourse(Long id, Course course) {
        Course c = getCourseById(id);
        c.setCourseName(course.getCourseName());
        c.setDescription(course.getDescription());
        c.setPrice(course.getPrice());
        c.setDuration(course.getDuration());
        c.setInstructorName(course.getInstructorName());
        return repo.save(c);
    }

    @Override
    public void deleteCourse(Long id) {
        repo.deleteById(id);
    }

}
