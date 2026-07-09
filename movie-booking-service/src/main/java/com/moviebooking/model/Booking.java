package com.moviebooking.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Booking {
	
	private Integer bookingId;
	private String movieTitle;
	private int noOfTickets;
	private double totalCost;

}
