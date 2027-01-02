package com.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dto.MovieRequest;
import com.dto.MovieResponse;
import com.entity.Movie;
import com.repo.MovieRepo;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MovieService {

	@Autowired
	private ModelMapper mapper;

	@Autowired
	private MovieRepo movieRepo;

	public MovieResponse addMovie(MovieRequest movieRequest) {
		log.debug("call AddMovie in Service {} ", movieRequest);
		Movie movie = mapper.map(movieRequest, Movie.class);
		Movie addedMovie = movieRepo.save(movie);
		log.info("Add Movie in DataBase");
		return mapper.map(addedMovie, MovieResponse.class);

	}

	public MovieResponse getMovieById(int id) {
		log.debug("call get by id method " + id);
		if (movieRepo.existsById(id)) {
			log.error("Not Found {} this id", id);
			System.out.println("error");
		}
		Movie movie = movieRepo.getById(id);
		log.info("get Movie {}", movie.getMovieName());
		return mapper.map(movie, MovieResponse.class);

	}

	public List<MovieResponse> getAllMovies() {
		log.debug("get all Movies");
//		Pageable pageable=PageRequest.of(0, 5);
//		movieRepo.findAll(pageable);
		List<Movie> movies = movieRepo.findAll();
		List<MovieResponse> movieResponses = new ArrayList<>();
		for (Movie movie : movies) {
			movieResponses.add(mapper.map(movie, MovieResponse.class));
		}
		log.info("get count {} return movies", movieResponses.size());
		return movieResponses;

	}

	public List<MovieResponse> getByName(String name) {

		log.debug("get all Movies");

		List<Movie> movies = movieRepo.searchByName(name);
		List<MovieResponse> movieResponses = new ArrayList<>();
		for (Movie movie : movies) {
			movieResponses.add(mapper.map(movie, MovieResponse.class));
		}
		log.info("get count {} return movies", movieResponses.size());

		return movieResponses;
	}

	public List<MovieResponse> getByDirector(String director) {
		log.debug("getByDirector all Movies");

		List<Movie> movies = movieRepo.getByDirector(director);
		List<MovieResponse> movieResponses = new ArrayList<>();
		for (Movie movie : movies) {
			movieResponses.add(mapper.map(movie, MovieResponse.class));
		}
		log.info("getByDirector count {} return movies", movieResponses.size());
		return movieResponses;

	}

	public Object getByActor(String actor) {

		log.debug("getByDirector all Movies");

		List<Movie> movies = movieRepo.getByActor(actor);
		List<MovieResponse> movieResponses = new ArrayList<>();
		for (Movie movie : movies) {
			movieResponses.add(mapper.map(movie, MovieResponse.class));
		}
		log.info("getByActor count {} return movies", movieResponses.size());
		return movieResponses;
	}

	public boolean existsByMovieName(String movieName) {

		return movieRepo.existsByMovieName(movieName);
	}

}
