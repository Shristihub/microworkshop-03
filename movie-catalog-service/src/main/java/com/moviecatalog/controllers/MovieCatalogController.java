package com.moviecatalog.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.moviecatalog.model.Movie;
import com.moviecatalog.service.IMovieCatalogService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/catalog-service/v1")
@RequiredArgsConstructor
public class MovieCatalogController {
	
	
	private final IMovieCatalogService catalogService;
	
//	http://localhost:8081/catalog-service/v1/movies
    @GetMapping("/movies")
	List<Movie> viewMovies(){
		return catalogService.getAllMovies();
	}
    
//    http://localhost:8081/catalog-service/v1/movies/genre/comedy
    @GetMapping("/movies/genre/{genre}")
	List<Movie> viewMoviesByGenre(@PathVariable String genre){
		return catalogService.getByGenre(genre);
	}
    
//    http://localhost:8081/catalog-service/v1/movies/language?lang=english
    @GetMapping("/movies/language")
	List<Movie> viewMoviesByLanguage(@RequestParam("lang") String language){
		return catalogService.getByLanguage(language);
	}
	
//  http://localhost:8081/catalog-service/v1/movies/movieId/1
   @GetMapping("/movies/movieId/{id}")
	Movie viewMoviesById(@PathVariable("id") int movieId) {
		return catalogService.getById(movieId);
	}
	
}
