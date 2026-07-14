package com.mits.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mits.exception.InvalidIdException;
import com.mits.model.Movie;
import com.mits.repository.MovieRepo;

@Service
public class MovieService {
	@Autowired
	private MovieRepo repo;

	public Movie saveMovie(Movie movie) {
		// TODO Auto-generated method stub
		return repo.save(movie);
	}

	public List<Movie> getMovie() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	public Movie getMovieById(Integer id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElseThrow(()->new InvalidIdException("ID not found"));
	}

	public String deleteById(Integer id) {
		// TODO Auto-generated method stub
		Movie f=repo.findById(id).orElseThrow(()->new InvalidIdException("ID not found"));
		repo.delete(f);
		return "Deleted successfully";
	}
}
