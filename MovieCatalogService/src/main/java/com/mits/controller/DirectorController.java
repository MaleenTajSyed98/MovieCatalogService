package com.mits.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mits.model.Director;
import com.mits.model.Movie;
import com.mits.service.DirectorService;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/director")
public class DirectorController {
	@Autowired
	private DirectorService service;
	
	@PostMapping("/save")
	public ResponseEntity<Director> saveDirector(@RequestBody Director d)
	{
		Director director=service.saveDirector(d);
		return new ResponseEntity<>(director,HttpStatus.CREATED);
	}
	
	@GetMapping("/get")
	public ResponseEntity<List<Director>> getDirectors()
	{
		List<Director> li=service.getDirectors();
		return new ResponseEntity<>(li,HttpStatus.OK);
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<Director> getDirectorById(@PathVariable Integer id)
	{
		Director did=service.getDirectorById(id);
		return new ResponseEntity<>(did,HttpStatus.OK);
	}
	
	@PutMapping("/put/{id}")
	public ResponseEntity<?> updateDirectorById(@PathVariable Integer id,@RequestBody Director dr)
	{
		Director old=service.getDirectorById(id);
		old.setName(dr.getName());
		old.setNationality(dr.getNationality());
		old.setBirthYear(dr.getBirthYear());
		Director up=service.saveDirector(old);
		return new ResponseEntity<>(up,HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteById(@PathVariable Integer id)
	{
		String d1=service.deleteById(id);
		return new ResponseEntity<>(d1,HttpStatus.OK);
	}
}
