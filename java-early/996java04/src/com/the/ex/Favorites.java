package com.the.ex;

public class Favorites {
	public static final String COLOR = "FAVORITE_COLOR";
	public static final String FAVORITE_COLOR = "파란색";
	public static final String FOOD = "FAVORITE_FOOD";
	public static final String FAVORITE_FOOD = "피자";

	public static void main(String[] args) {
		System.out.print(Favorites.COLOR);
		System.out.print("=");
		System.out.println(Favorites.FAVORITE_COLOR);
		System.out.print(Favorites.FOOD);
		System.out.print("=");
		System.out.print(Favorites.FAVORITE_FOOD);
	}

}
