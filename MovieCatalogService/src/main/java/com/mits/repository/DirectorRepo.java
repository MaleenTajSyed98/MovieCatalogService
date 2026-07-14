package com.mits.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mits.model.Director;
import com.mits.model.Movie;

@Repository
public interface DirectorRepo extends JpaRepository<Director,Integer>{

}
