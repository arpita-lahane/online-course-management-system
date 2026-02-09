package com.arpitaandjava.service;

import java.util.List;

import com.arpitaandjava.entity.Enrollment;

public interface EnrollementService {

	Enrollment enroll(Long userId, Long courseId);

	List<Enrollment> getEnrollmentsByUser(Long userId);

	List<Enrollment> getAllEnrollments();
	
	

}
