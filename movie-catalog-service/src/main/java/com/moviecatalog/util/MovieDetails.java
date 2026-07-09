package com.moviecatalog.util;

import java.util.List;

import org.springframework.stereotype.Component;

import com.moviecatalog.model.Movie;

@Component
public class MovieDetails {
	
	public List<Movie> fetchMovies(){
		
		return List.of(
			 new Movie(1,"Tangled","Animation","English"),
			 new Movie(2,"24","Thriller","Tamil"),
			 new Movie(3,"Cocoa","Animation","English"),
			 new Movie(4,"Dhrisyam","Thriller","Malayalam"),
			 new Movie(5,"Poonjira","Thriller","Malayalam")
		);
		
	}

}
