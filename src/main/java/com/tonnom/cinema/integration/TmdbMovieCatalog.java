package com.tonnom.cinema.integration;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.tonnom.cinema.integration.dto.TmdbMovieDetails;
import com.tonnom.cinema.integration.dto.TmdbMovieList;
import com.tonnom.cinema.movie.model.Genre;
import com.tonnom.cinema.movie.model.Movie;
import com.tonnom.cinema.movie.repository.GenreRepository;
import com.tonnom.cinema.movie.repository.MovieRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TmdbMovieCatalog {
    private static final int MAX_MOVIES = 12;
    private final TmdbClient tmdb;


    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;
    
    public List<Movie> loadMovies(){
        TmdbMovieList list = tmdb.nowPlaying(1);
        List<TmdbMovieDetails> details = list.results().stream()
            .limit(MAX_MOVIES)
            .map(item -> tmdb.details(item.id()))
            .toList();

        List<Movie> saved = new ArrayList<>();

        for(TmdbMovieDetails d : details){
            Movie movie = movieRepository.findByTmdbId(d.id()).orElseGet(Movie::new);
            fill(movie, d);
            saved.add(movieRepository.save(movie));
        }

        return saved;
    }

    private void fill(Movie movie, TmdbMovieDetails d){
        movie.setTmdbId(d.id());
        movie.setTitle(d.title());
        movie.setSynopsis(d.overview());
        movie.setDuration(d.runtime());
        movie.setPosterUrl(tmdb.imageUrl(d.posterPath(), "w500"));
        movie.setBackdropUrl(tmdb.imageUrl(d.backdropPath(), "w1280"));
        movie.setReleaseDate(d.releaseDate());
        movie.setLanguage(d.originalLanguage());
        movie.setCastNames(cast(d));
        movie.setGenres(genres(d));
    }

    private String cast (TmdbMovieDetails d){
        if (d.credits() == null) return null;

        return d.credits().cast().stream()
            .sorted((a, b) -> Integer.compare(a.order(), b.order()))
            .limit(4)
            .map(TmdbMovieDetails.Cast::name)
            .collect(Collectors.joining(""));
    }

    private Set<Genre> genres(TmdbMovieDetails d){
        if(d.genres() == null) return new HashSet<>();

        return d.genres().stream()
            .map(g -> genreRepository.findByName(g.name())
                        .orElseGet(() ->genreRepository.save(Genre.builder().name(g.name()).build())))
            .collect(Collectors.toCollection(HashSet::new));


    }
}
