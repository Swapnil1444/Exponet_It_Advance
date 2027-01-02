package com.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.entity.Movie;

@Repository
public interface MovieRepo extends JpaRepository<Movie, Integer> {

	

	
	@Query("SELECT m FROM Movie m WHERE m.movieName  LIKE :name% ")
	public List<Movie> searchByName(@Param("name") String name);
	
	//
	public List<Movie> findByMovieName(String movieName);
	public List<Movie> getByDirector(String director);
	public List<Movie> getByActor(String actor);
	
	public boolean existsByMovieName(String name);
	public long countByMovieName(String movieName);
	public long deleteByMovieName(String moviename);
	public List<Movie> removeByMovieName(String movieName);
	
	//condition
	public List<Movie> findByMovieNameAndDirector(String movieName, String director );
	public List<Movie> findByMovieNameOrDirector(String movieName, String director );
	public List<Movie> findByRatingBetween(int min, int max );
	public List<Movie> findByRatingGreaterThan(int num);
	public List<Movie> findByRatingLessThan(int num);
	public List<Movie> findByRatingGreaterThanEqual(int num);
	public List<Movie> findByRatingLessThanEqual(int num);
	         
	
	
}
