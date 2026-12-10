package com.cby.day20260820.classex;

import java.util.Objects;

public class Movie {
	private String title = "";
	private int price = 0;
	private int totalSeats = 0;
	public Movie(String title, int price, int totalSeats) {
		super();
		this.title = title;
		this.price = price;
		this.totalSeats = totalSeats;
	}
	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(price), title, Integer.valueOf(totalSeats));
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Movie other = (Movie) obj;
		return price == other.price && Objects.equals(title, other.title) && totalSeats == other.totalSeats;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public int getTotalSeats() {
		return totalSeats;
	}
	public void setTotalSeats(int totalSeats) {
		this.totalSeats = totalSeats;
	}
	@Override
	public String toString() {
		return "Movie [영화 제목 = " + title + ", 가격 = " + price +"원" + ", 총 좌석 수 = " + totalSeats + "]";
	}
}
