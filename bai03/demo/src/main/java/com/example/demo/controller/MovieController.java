package com.example.demo.controller;

import com.example.demo.entity.Movie;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/v1")
@RestController
public class MovieController{
    @GetMapping("/movies")
    public Movie getMovieByGenre(@RequestParam(required = false) String genre){
        Movie movie = new Movie();
        if(genre != null){
            movie.setGenre(genre);
        }
        return movie;
    }

    @GetMapping("/movies/{id}")
    public Movie getMovieById(@PathVariable Long id){
        Movie movie = new Movie();
        if(id != null){
            movie.setId(id);
        }
        return movie;
    }
}
