package com.mits.controller;

import java.util.ArrayList;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mits.model.Genre;
import com.mits.model.Movie;
import com.mits.service.MovieService;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/movie")
public class MovieController {
	@Autowired
	private MovieService service;
	@PostMapping("/save")
	public ResponseEntity<Movie> saveMovie(@RequestBody Movie movie)
	{
		Movie m=service.saveMovie(movie);
		return new ResponseEntity<>(m,HttpStatus.CREATED);
	}
	
	@GetMapping("/get")
	public ResponseEntity<List<Movie>> getMovie()
	{
		List<Movie> li=service.getMovie();
		return new ResponseEntity<>(li,HttpStatus.OK);
	}
	
	@GetMapping("/get/fil")
	public ResponseEntity<?> getMovieByGenere(@RequestParam String mv)
	{
		List<Movie> mov=service.getMovie();
		List<String> ans=new ArrayList<>();
		for(Movie m:mov)
		{
			List<Genre> lis=m.getGenres();
			for(Genre i:lis)
			{
				if(i.getName().equalsIgnoreCase(mv))
				{
					ans.add(m.getTitle());
					break;
				}
			}
		}
		return new ResponseEntity<>(ans,HttpStatus.OK);
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<Movie> getMovieById(@PathVariable Integer id,Map<Integer,String> hm)
	{
		Movie d=service.getMovieById(id);
		return new ResponseEntity<>(d,HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteById(@PathVariable Integer id)
	{
		String s=service.deleteById(id);
		return new ResponseEntity<>(s,HttpStatus.OK);
	}
}
