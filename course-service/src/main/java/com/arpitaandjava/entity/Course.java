package com.arpitaandjava.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="course")
@Data
public class Course {
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;

     private String courseName;
     
    private String description;
    
    private double price;
    
    private String duration;
    
    private String instructorName;

	
    

    // getters & setters

}
