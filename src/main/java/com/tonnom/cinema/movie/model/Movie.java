package com.tonnom.cinema.movie.model;

import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
@Table(name = "movies")
@Getter
@Setter
@Builder 
@NoArgsConstructor
@AllArgsConstructor 
public class Movie {
    @Id 
    @Column(name="movie_id", nullable = false, unique = true)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name="title", nullable = false)
    private String title;

    @Column (name="duration", nullable = false)
    private int duration;

    @Column(name = "synopsis")
    private String synopsis;

    @Column(name = "poster_url")
    private String posterUrl;

    @Column(name = "backdrop_url")
    private String backdropUrl;

    @Column(name = "trailer_url")
    private String trailerUrl;

    @Column(name = "rating", precision = 3, scale = 1)
    private BigDecimal rating;        

    @Column(name = "age_rating")
    private String ageRating;        

    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Column(name = "language")
    private String language;          

    @Column(name = "director")
    private String director;

    @Column(name = "cast_names")
    private String castNames;          

    @Column(name = "tmdb_id", unique = true)
    private Long tmdbId;

    @ManyToMany
    @JoinTable(
        name = "movie_genres",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name="genre_id")
    )
    @Builder.Default
    private Set<Genre> genres= new HashSet<>();

}
