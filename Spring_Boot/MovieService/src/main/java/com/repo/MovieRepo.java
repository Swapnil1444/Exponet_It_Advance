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
	
}
