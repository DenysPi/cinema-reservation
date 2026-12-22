package com.tonnom.cinema.integration;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.tonnom.cinema.integration.dto.TmdbMovieDetails;
import com.tonnom.cinema.integration.dto.TmdbMovieList;

import lombok.RequiredArgsConstructor;

@Component
@ConditionalOnProperty(name = "tmdb.enabled", havingValue = "true")
@RequiredArgsConstructor
public class TmdbClient {
    
    private final RestClient tmdbRestClient;
    private final TmdbProperties props;

    public TmdbMovieList nowPlaying(int page){
        return tmdbRestClient.get()
            .uri(uri -> uri.path("/movie/now_playing")
                        .queryParam("page", page)
                        .build())
                .retrieve()
                .body(TmdbMovieList.class);
    }

    public TmdbMovieDetails details(long tmdbid){
        return tmdbRestClient.get()
            .uri(uri -> uri.path("/movie/{id}")
                        .queryParam("append_to_response", "credits,videos,release_dates")
                        .build(tmdbid))
                .retrieve()
                .body(TmdbMovieDetails.class);
    }

    public String imageUrl(String path, String size){
        return props.baseUrl() + "/" + size + path;
    }
}
