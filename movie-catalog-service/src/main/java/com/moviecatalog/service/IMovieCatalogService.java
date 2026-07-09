package com.moviecatalog.service;

import java.util.List;

import com.moviecatalog.model.Movie;

public interface IMovieCatalogService {
	
	List<Movie> getAllMovies();
	List<Movie> getByGenre(String genre);
	List<Movie> getByLanguage(String language);
	Movie getById(int movieId);
	

}
