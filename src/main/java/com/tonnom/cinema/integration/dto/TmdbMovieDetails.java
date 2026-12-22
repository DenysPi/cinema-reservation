package com.tonnom.cinema.integration.dto;

import java.time.LocalDate;
import java.util.List;



import com.fasterxml.jackson.annotation.JsonProperty;

public record TmdbMovieDetails(
    Long id,
    String title,
    String overview,
    int runtime,
    @JsonProperty("poster_path") String posterPath,
    @JsonProperty("backdrop_path") String backdropPath,
    @JsonProperty("release_date") LocalDate releaseDate,
    @JsonProperty("vote_average") Double voteAverage,
    @JsonProperty("original_language") String originalLanguage,

    List<Genre> genres,
    Credits credits



) {
    public record Genre(Long id, String name) {
    }

    public record Credits(List<Cast> cast, List<Crew> crew) {
    }

    public record Cast(String name, int order) {
    }

    public record Crew(String name, String job) {
    }
}
