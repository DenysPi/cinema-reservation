package com.tonnom.cinema.config;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.tonnom.cinema.hall.model.Hall;
import com.tonnom.cinema.hall.model.Seat;
import com.tonnom.cinema.hall.repository.HallRepository;
import com.tonnom.cinema.hall.repository.SeatRepository;
import com.tonnom.cinema.integration.TmdbMovieCatalog;
import com.tonnom.cinema.movie.model.Movie;
import com.tonnom.cinema.movie.repository.MovieRepository;

import com.tonnom.cinema.screening.model.Screening;
import com.tonnom.cinema.screening.repository.ScreeningRepository;
import com.tonnom.cinema.user.model.Role;
import com.tonnom.cinema.user.model.User;
import com.tonnom.cinema.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component 
@RequiredArgsConstructor 
@Slf4j 
public class DataSeeder implements CommandLineRunner {


    private final TmdbMovieCatalog movieCatalog;

    private final MovieRepository movieRepository;
    private final ScreeningRepository screeningRepository;
    private final UserRepository userRepository;
    private final HallRepository hallRepository;
    private final SeatRepository seatRepository;

        
    private final PasswordEncoder passwordEncoder;


    @Override 
    public void run(String... args){
        if(movieRepository.count()>0){
            return ;
        }
        
        List<Movie> movies = movieCatalog.loadMovies();
        List<Hall> halls = seedHalls();
        seedScreenings(movies, halls);
        
        String hash = passwordEncoder.encode("password_1234");


        List<User> users = new ArrayList<>();
        for (int i = 1; i <= 1000; i++) {
                users.add(User.builder()
                        .firstName("User" + i)
                        .email("user"+i+"@gmail.com")
                        .password(hash)
                        .role(Role.USER)
                        .build());
        }
        userRepository.saveAll(users);
        log.info("Data inserted");
    }
    

    private List<Hall> seedHalls(){
        return List.of(
            createHall("Hall 1", 10, 12),
            createHall("Hall 2", 8, 10),
            createHall("Hall 3", 12, 12)
            
        );
    }
    private Hall createHall(String name, int rows, int seatsPerRow){
        Hall hall = hallRepository.save(Hall.builder()
                .name(name)
                .rowCount(rows)
                .seatsPerRow(seatsPerRow)
                .build());

        List<Seat> seats = new ArrayList<>();
        for (int row = 0; row < rows; row++) {
            String label = String.valueOf((char) ('A' + row));
            for (int number = 1; number <= seatsPerRow; number++) {
                seats.add(Seat.builder()
                        .hall(hall)
                        .rowLabel(label)
                        .seatNumber(number)
                        .build());
            }
        }
        seatRepository.saveAll(seats);
        return hall;
        
        
    }
    private void seedScreenings(List<Movie> movies, List<Hall> halls){
        if (movies.isEmpty()) return ;

        List<Screening> screenings = new ArrayList<>();
        int next = 0;
        for (int day = 0; day < 7; day++){
            LocalDateTime start = LocalDateTime.now().plusDays(day);
            for (Hall hall: halls){
                Movie movie = movies.get(next%movies.size());
                screenings.add(createScreening(movie, hall, start));
                next++;
            }
        }
    }

    private Screening createScreening(Movie movie, Hall hall, LocalDateTime start){
        return Screening.builder()
            .movie(movie) 
            .hall(hall)
            .startTime(start)
            .endTime(start.plusMinutes(movie.getDuration()))
            .price(15)    
            .build();
    }
}
