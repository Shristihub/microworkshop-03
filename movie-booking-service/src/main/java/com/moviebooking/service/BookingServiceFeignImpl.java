package com.moviebooking.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.moviebooking.feign.ICatalogFeignClient;
import com.moviebooking.model.Booking;
import com.moviebooking.model.Movie;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookingServiceFeignImpl implements IBookingService {

	private final ICatalogFeignClient feignClient;
	@Override
	public Booking bookTicket(int movieId, int noOfTickets) {
		Movie movie = feignClient.viewMoviesById(movieId);
		if (movie == null)
			throw new RuntimeException("invalid Id");
		// create a booking object
		Booking booking = new Booking(1,movie.getTitle(),noOfTickets,noOfTickets * 80);
		return booking;
	}

	@Override
	public Booking bookByLanguageAndTitle(String language, String title, int count) {
		List<Movie> movies = feignClient.viewMoviesByLanguage(language);
		Movie nmovie = movies.stream()
		       .filter(movie->movie.getTitle().equals(title))
		       .findFirst()
		       .orElseThrow(()->new RuntimeException("movie not available"));
		// create a booking object
		Booking booking = new Booking(1,nmovie.getTitle(),count,count*80);
		return booking;
	}

	@Override
	public List<Movie> getByGenre(String genre) {
		List<Movie> movies = feignClient.viewMoviesByGenre(genre);
		if (movies.isEmpty())
			throw new RuntimeException("genre not available");
		return movies.stream()
		      .sorted(Comparator.comparing(Movie::getTitle))
		      .toList();
	}

	@Override
	public List<Movie> getAllMovies() {
		List<Movie> movies = feignClient.viewMovies();
		if (movies.isEmpty())
			throw new RuntimeException("genre not available");
		return movies.stream()
		      .sorted(Comparator.comparing(Movie::getTitle))
		      .toList();
	}

}
