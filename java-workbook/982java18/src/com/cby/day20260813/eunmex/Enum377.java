package com.cby.day20260813.eunmex;

public class Enum377 {

	public static void main(String[] args) {
		Season[] seasons = Season.values();
		
		Season currentSeason = Season.AUTUMN;
		for(Season season : seasons) {
			if(season == currentSeason) {
				switch(season) {
				case SPRING:
					System.out.println("꽃 구경하기");
					break;
				case SUMMER:
					System.out.println("해수욕");
					break;
				case AUTUMN:
					System.out.println("단풍 구경하기");
					break;
				case WINTER:
					System.out.println("눈싸움");
					break;
				}
			}
			
			
		}

	}

}
