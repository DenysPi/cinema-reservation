package com.tonnom.cinema.movie.model;

import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@Table(name = "genres")
@Getter
@Setter
@Builder 
@NoArgsConstructor
@AllArgsConstructor 
public class Genre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "genre_id")     
    private Long id;

    @Column(name = "name", nullable = false, unique = true)
    private String name;

}
