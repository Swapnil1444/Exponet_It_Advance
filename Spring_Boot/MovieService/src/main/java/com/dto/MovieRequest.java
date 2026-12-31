package com.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MovieRequest {


	    @NotBlank(message = "Movie name is required")
	   	private String movieName;

	    @NotBlank(message = "Director name is required")
	    private String director;

	    @NotBlank(message = "Actor name is required")
	    private String actor;

	    @NotBlank(message = "Actress name is required")
	    private String actress;

	    @NotBlank(message = "Genre is required")
	    private String genre;

	    @NotBlank(message = "Language is required")
	    private String language;

	    @NotNull(message = "Release date is required")
	    @PastOrPresent(message = "Release date cannot be in the future")
	    private LocalDate releaseDate;

	    @Min(value = 1, message = "Duration must be at least 1 minute")
	    private int duration;

	    @Min(value = 0, message = "Rating cannot be negative")
	    @Max(value = 10, message = "Rating cannot exceed 10")
	    private double rating;

	    @Positive(message = "Budget must be positive")
	    private double budget;

	    @Min(value = 0, message = "Collection cannot be negative")
	    private double collection;

	    private String description;

	    private boolean isAvailable;

	

}
