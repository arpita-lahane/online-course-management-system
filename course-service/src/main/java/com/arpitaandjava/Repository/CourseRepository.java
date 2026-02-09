package com.arpitaandjava.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.arpitaandjava.entity.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course,Integer>{

	Optional<Course> findById(Long id);

	void deleteById(Long id);
	

}
