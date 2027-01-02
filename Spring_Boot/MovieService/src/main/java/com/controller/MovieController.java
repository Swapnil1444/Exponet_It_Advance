package com.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dto.MovieApiResponce;
import com.dto.MovieRequest;
import com.dto.MovieResponse;
import com.service.MovieService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/movie")
@Slf4j
public class MovieController {

	@Autowired
	MovieService movieService;

	@PostMapping("/add")
	public ResponseEntity<MovieApiResponce> addMovie(@Valid @RequestBody MovieRequest movieRequest) {
		log.info("call add movie method :{}", movieRequest);

		MovieResponse movieResponse = movieService.addMovie(movieRequest);
		System.out.println(movieResponse);
		return new ResponseEntity<MovieApiResponce>(MovieApiResponce.builder().data(movieResponse).success(true)
				.msg("add Movie Sueecssfully").statusCode(201).timeStamp(LocalDateTime.now()).build(),
				HttpStatus.CREATED);
	}

	@GetMapping("/getMovieById/{id}")
	public ResponseEntity<MovieApiResponce> getMovieById(@PathVariable("id") int id) {

		return new ResponseEntity<MovieApiResponce>(MovieApiResponce.builder().data(movieService.getMovieById(id))
				.msg("get Movie Sueecssfully").success(true).statusCode(202).timeStamp(LocalDateTime.now()).build(),
				HttpStatus.ACCEPTED);

	}

	@GetMapping("/getAllMovies")
	public ResponseEntity<MovieApiResponce> getAllMovies() {
		return new ResponseEntity<MovieApiResponce>(MovieApiResponce.builder().data(movieService.getAllMovies())
				.msg("get all Movies").statusCode(202).success(true).timeStamp(LocalDateTime.now()).build(),
				HttpStatus.ACCEPTED);
	}

	@GetMapping("/searchByName/{name}")
	public ResponseEntity<MovieApiResponce> getMovieByName(@PathVariable("name") String name){
		return new ResponseEntity<MovieApiResponce>(MovieApiResponce.builder().data(movieService.getByName(name)).msg("get Movies")
				.statusCode(302).timeStamp(LocalDateTime.now()).success(true).build(),HttpStatus.FOUND);
	}
	
	
	@GetMapping("/getByDirector/{director}")
	public ResponseEntity<MovieApiResponce> getByDirector(@PathVariable("director") String director){
		return new ResponseEntity<MovieApiResponce>(MovieApiResponce.builder()
				.data(movieService.getByDirector(director)).msg(director+" get movies ").statusCode(302).timeStamp(LocalDateTime.now()).success(true).build(), HttpStatus.ACCEPTED);
	}
	
	@GetMapping("/getByActor/{actor}")
	public ResponseEntity<MovieApiResponce> getByActor(@PathVariable("actor") String actor){
		return new ResponseEntity<MovieApiResponce>(MovieApiResponce.builder()
				.data(movieService.getByActor(actor)).msg(actor+" get movies ").statusCode(302).timeStamp(LocalDateTime.now()).success(true).build(), HttpStatus.ACCEPTED);
	}
	@GetMapping("/existsByMovieName/{movieName}")
	public ResponseEntity<MovieApiResponce> existsByMovieName(@PathVariable("movieName") String movieName){
		return new ResponseEntity<MovieApiResponce>(MovieApiResponce.builder()
				.data(movieService.existsByMovieName(movieName)).msg(movieName+" Chack movies ").statusCode(302).timeStamp(LocalDateTime.now()).success(true).build(), HttpStatus.ACCEPTED);
	}
	
	
}
