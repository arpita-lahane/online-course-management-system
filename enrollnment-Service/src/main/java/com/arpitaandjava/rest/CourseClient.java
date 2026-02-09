package com.arpitaandjava.rest;

import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "COURSE-SERVICE",url = "http://localhost:8081")
//@CrossOrigin(origins = "http://localhost:4200") // Angular port
public interface CourseClient {

    @GetMapping("/courses/{id}")
    Object getCourseById(@PathVariable Long id);
}
