package com.mits.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mits.model.Genre;
import com.mits.service.GenreService;

@RestController
@RequestMapping("/api/genre")
public class GenreController {
	@Autowired
	private GenreService service;
	
	@PostMapping("/save")
	public ResponseEntity<Genre> saveGenre(@RequestBody Genre g)
	{
		Genre g1=service.saveGenre(g);
		return new ResponseEntity<>(g1,HttpStatus.CREATED);
	}
	
	@GetMapping("/get")
	public ResponseEntity<List<Genre>> getGenre()
	{
		List<Genre> li=service.getGenre();
		return new ResponseEntity<>(li,HttpStatus.OK);
	}
}
