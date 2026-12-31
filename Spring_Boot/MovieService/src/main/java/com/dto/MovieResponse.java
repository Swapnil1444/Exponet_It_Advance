package com.dto;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MovieResponse {

	private int id;

	private String movieName;

	private String director;

	private String actor;

	private String actress;

	private String genre;

	private String language;

	private LocalDate releaseDate;

	private int duration;

	private double rating;

	private double budget;

	private double collection;

	private String description;

	private boolean isAvailable;
}
