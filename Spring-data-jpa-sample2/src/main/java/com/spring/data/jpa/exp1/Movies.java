package com.spring.data.jpa.exp1;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Movies {
	@Id
	private int movieCode;
	@Column
	private String MovieName;
	@Column
	private double Movieprice;
	@Column
	private String category;
	public Movies() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Movies(int movieCode, String movieName, double movieprice, String category) {
		super();
		this.movieCode = movieCode;
		MovieName = movieName;
		Movieprice = movieprice;
		this.category = category;
	}
	public int getMovieCode() {
		return movieCode;
	}
	public void setMovieCode(int movieCode) {
		this.movieCode = movieCode;
	}
	public String getMovieName() {
		return MovieName;
	}
	public void setMovieName(String movieName) {
		MovieName = movieName;
	}
	public double getMovieprice() {
		return Movieprice;
	}
	public void setMovieprice(double movieprice) {
		Movieprice = movieprice;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	@Override
	public int hashCode() {
		return Objects.hash(MovieName, Movieprice, category, movieCode);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Movies other = (Movies) obj;
		return Objects.equals(MovieName, other.MovieName)
				&& Double.doubleToLongBits(Movieprice) == Double.doubleToLongBits(other.Movieprice)
				&& Objects.equals(category, other.category) && movieCode == other.movieCode;
	}
	
	
}
