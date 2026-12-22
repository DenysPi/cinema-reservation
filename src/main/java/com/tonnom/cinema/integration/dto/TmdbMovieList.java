package com.tonnom.cinema.integration.dto;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
public record TmdbMovieList (
    int page,
    @JsonProperty("total_pages") int totalPages,
    List<Item> results
) {
    public record Item(
        Long id
    ){

    }
}
