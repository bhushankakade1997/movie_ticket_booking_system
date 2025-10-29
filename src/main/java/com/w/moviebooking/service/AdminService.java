package com.w.moviebooking.service;

import com.dw.w.model.Movie;
import com.dw.w.model.Show;
import com.dw.w.repo.MovieRepository;
import com.dw.w.repo.ShowRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
 private final MovieRepository movieRepo;
 private final ShowRepository showRepo;
 public AdminService(MovieRepository m, ShowRepository s){this.movieRepo=m;this.showRepo=s;}
 public Movie addMovie(Movie m){return movieRepo.save(m);}
 public List<Movie> allMovies(){return movieRepo.findAll();}
 public Show addShow(Show s){return showRepo.save(s);}
 public List<Show> allShows(){return showRepo.findAll();}
}
