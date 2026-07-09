package com.moviebooking.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.moviebooking.model.Movie;

//pass the application name of the microservice to which you want to communicate
@FeignClient(name = "movie-catalog")
public interface ICatalogFeignClient {

	// add the restend points of the other service as abstract methids
	// feign will create the implementation for these

//	http://movie-catalog/catalog-service/v1/movies

	@GetMapping("/catalog-service/v1/movies")
	List<Movie> viewMovies();

//  http://movie-catalog/catalog-service/v1/movies/genre/comedy
	@GetMapping("/catalog-service/v1//movies/genre/{genre}")
	List<Movie> viewMoviesByGenre(@PathVariable String genre);

//http://movie-catalog/catalog-service/v1/movies/language?lang=english
	@GetMapping("/catalog-service/v1//movies/language")
	List<Movie> viewMoviesByLanguage(@RequestParam("lang") String language);

//http://movie-catalog/catalog-service/v1/movies/movieId/1
	@GetMapping("/catalog-service/v1//movies/movieId/{id}")
	Movie viewMoviesById(@PathVariable("id") int movieId);
}
