package com.mits.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mits.model.Genre;
import com.mits.repository.GenreRepo;

@Service
public class GenreService {
	@Autowired
	private GenreRepo repo;
	public Genre saveGenre(Genre g) {
		// TODO Auto-generated method stub
		return repo.save(g);
	}
	public List<Genre> getGenre() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

}
