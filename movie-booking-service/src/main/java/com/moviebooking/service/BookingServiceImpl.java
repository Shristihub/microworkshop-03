package com.moviebooking.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.moviebooking.model.Booking;
import com.moviebooking.model.Movie;

//@Service
public class BookingServiceImpl implements IBookingService {

	private RestClient restClient;
	// pass the application name of catalog-service
	private final String BASEURL = "http://movie-catalog/catalog-service/v1/movies";

	public BookingServiceImpl(@Qualifier("loadBalancedbuilder") RestClient.Builder builder) {
		super();
		this.restClient = builder.build(); // returns a ref of RestClient
	}

//	 http://localhost:8081/catalog-service/v1/movies
	@Override
	public List<Movie> getAllMovies() {
		List<Movie> movies = restClient
				          .get()
				          .uri(BASEURL)
				          .retrieve()
				          .body(new ParameterizedTypeReference<List<Movie>>() {});
		if (movies.isEmpty())
			throw new RuntimeException("genre not available");
		return movies.stream()
		      .sorted(Comparator.comparing(Movie::getTitle))
		      .toList();
	}

//	 http://localhost:8081/catalog-service/v1/movies/genre/comedy
	@Override
	public List<Movie> getByGenre(String genre) {
		List<Movie> movies = restClient
				.get()
				.uri(BASEURL.concat("/genre/{genre}"), genre)
				.retrieve()
				.body(new ParameterizedTypeReference<List<Movie>>() {});
		if (movies.isEmpty())
			throw new RuntimeException("genre not available");
		return movies.stream()
		      .sorted(Comparator.comparing(Movie::getTitle))
		      .toList();
	}

//	http://localhost:8081/catalog-service/v1/movies/movieId/1
	@Override
	public Booking bookTicket(int movieId, int noOfTickets) {
		Movie movie = restClient
				.get()
				.uri(BASEURL
				.concat("/movieId/{movieId}"), movieId)
				.retrieve().body(Movie.class);
		if (movie == null)
			throw new RuntimeException("invalid Id");
		// create a booking object
		Booking booking = new Booking();
		booking.setBookingId(1);
		booking.setMovieTitle(movie.getTitle());
		booking.setNoOfTickets(noOfTickets);
		booking.setTotalCost(noOfTickets * 100);
		return booking;

	}

	@Override
	public Booking bookByLanguageAndTitle(String language, String title, int count) {
		// TODO Auto-generated method stub
		return null;
	}

}
