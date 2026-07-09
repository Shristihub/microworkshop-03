package com.moviecatalog.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.moviecatalog.model.Movie;
import com.moviecatalog.util.MovieDetails;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MovieCatalogServiceImpl implements IMovieCatalogService{
	
	private final MovieDetails movieDetails;
	
	@Override
	public List<Movie> getAllMovies() {
		return movieDetails.fetchMovies();
	}

	@Override
	public List<Movie> getByGenre(String genre) {
		//get the movies,stream(),filter(), toList
		return movieDetails.fetchMovies().stream()
				 .filter(movie->movie.getGenre().equals(genre))
				 .toList();
	}

	@Override
	public List<Movie> getByLanguage(String language) {
		return movieDetails.fetchMovies().stream()
				 .filter(movie->movie.getLanguage().equals(language))
				 .toList();
	}

	@Override
	public Movie getById(int movieId) {
		return movieDetails.fetchMovies().stream()
				 .filter(movie->movie.getMovieId()==movieId)
				 .findFirst()
				 .orElseThrow(()-> new RuntimeException("invalid id"));
	}

}
