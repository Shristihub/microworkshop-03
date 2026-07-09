package com.moviebooking.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.moviebooking.model.Booking;
import com.moviebooking.model.Movie;
import com.moviebooking.service.IBookingService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/booking-service/v1")
@RequiredArgsConstructor
public class BookingController {
	
	private final IBookingService bookingService;
	
	 
//	http://localhost:8082/booking-service/v1/booking/movieId/1/ticketcount/3
	@GetMapping("/booking/movieId/{movieId}/ticketcount/{noOfTickets}")
    Booking bookTicket(@PathVariable int movieId,@PathVariable int noOfTickets ){
		return bookingService.bookTicket(movieId, noOfTickets);
	}
	
//	http://localhost:8082/booking-service/v1/booking/language/English/title/A
	
	@GetMapping("/booking/language/{language}/title/{title}/ticketcount/{count}")
    Booking bookByLanguageAndTitle(
    		@PathVariable String language,
    		@PathVariable String title,
    		@PathVariable int count){
    	  return bookingService.bookByLanguageAndTitle(language, title, count);
    }
	
//	http://localhost:8082/booking-service/v1/booking/genre/Thriller
	@GetMapping("/booking/genre/{genre}")
    List<Movie> fetchByGenre(@PathVariable String genre){
		 // get the movies sorted by title
    	  return bookingService.getByGenre(genre);
    }
	
//	http://localhost:8082/booking-service/v1/booking
	@GetMapping("/booking")
    List<Movie> showAllMovies(){
		 // get the movies sorted by title
    	  return bookingService.getAllMovies();
    }

	
}
