package com.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Movie {


	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;

	    
	    @Column(nullable = false, unique = true, length = 100)
	    private String movieName;

	    
	    @Column(nullable = false, length = 100)
	    private String director;

	    
	    @Column(nullable = false, length = 100)
	    private String actor;

	    
	    @Column(nullable = false, length = 100)
	    private String actress;

	    
	    @Column(nullable = false, length = 50)
	    private String genre;

	   
	    @Column(nullable = false, length = 50)
	    private String language;

	    
	    @Column(nullable = false)
	    private LocalDate releaseDate;

	    @Column(nullable = false)
	    private int duration;

	    
	    @Column(nullable = false)
	    private double rating;

	    
	    @Column(nullable = false)
	    private double budget;

	   
	    @Column(nullable = false)
	    private double collection;

	    @Column(length = 500)
	    private String description;

	    @Column(nullable = false)
	    private boolean isAvailable;

}
