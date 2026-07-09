package com.moviebooking.service;

import java.util.List;

import com.moviebooking.model.Booking;
import com.moviebooking.model.Movie;

public interface IBookingService {
	Booking bookTicket(int movieId, int noOfTickets);
	Booking bookByLanguageAndTitle(String language, String title, int count);

	List<Movie> getByGenre(String genre);

	List<Movie> getAllMovies();
}
