package com.arpitaandjava.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.arpitaandjava.Repository.CourseRepository;
import com.arpitaandjava.entity.Course;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/courses")
//@CrossOrigin(origins = "http://localhost:4200")
public class CourseRestController {

    @Autowired
    private CourseRepository repo;

    // GET ALL
    @GetMapping
    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    // ADD
    @PostMapping
    public Course addCourse(@RequestBody Course course) {
        return repo.save(course);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourse(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable Long id, @RequestBody Course course) {
        course.setId(id);   // IMPORTANT
        return repo.save(course);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @Transactional
    public void deleteCourse(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
