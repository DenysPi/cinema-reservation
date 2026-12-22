package com.tonnom.cinema.movie.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tonnom.cinema.movie.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    
    Optional<Movie> findByTmdbId(Long tmdbId);
} 
