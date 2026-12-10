package com.cby.day20260806.controlex;
import java.time.LocalDateTime;
import java.time.DayOfWeek;


public class Class290_07 {

	public static void main(String[] args) {
		LocalDateTime now = LocalDateTime.now();
		System.out.println(now);
		DayOfWeek dayOfWeek = now.getDayOfWeek();
		int i = dayOfWeek.getValue();
		System.out.println(i);
		
		switch(i) {
		case 1:
			System.out.println("월요일");
			break;
		case 2:
			System.out.println("화요일");
			break;
		case 3:
			System.out.println("수요일");
			break;
		case 4:
			System.out.println("목요일");
			break;
		case 5:
			System.out.println("금요일");
			break;
		case 6:
			System.out.println("토요일");
			break;
		case 7:
			System.out.println("일요일");
			break;
		}


	}

}
