package com.mits.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mits.model.Genre;
@Repository
public interface GenreRepo extends JpaRepository<Genre,Integer>{

}
