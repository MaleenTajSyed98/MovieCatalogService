package com.mits.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mits.exception.InvalidIdException;
import com.mits.model.Director;
import com.mits.model.Movie;
import com.mits.repository.DirectorRepo;

@Service
public class DirectorService {
	@Autowired
	private DirectorRepo repo;
	public Director saveDirector(Director d) {
		// TODO Auto-generated method stub
		return repo.save(d);
	}
	public List<Director> getDirectors() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}
	public Director getDirectorById(Integer id) {
		// TODO Auto-generated method stub
		return (repo.findById(id)).orElseThrow(()->new InvalidIdException("ID not found"));
	}
	public String deleteById(Integer id) {
		// TODO Auto-generated method stub
		Director k=(repo.findById(id)).orElseThrow(()->new InvalidIdException("ID not found"));
		repo.delete(k);
		return "Deleted successfully";
	}
}
