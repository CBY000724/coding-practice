package com.cby.day20260820.ex;

import java.util.ArrayList;
import java.util.Scanner;

import com.cby.day20260820.classex.Movie;

public class TicketBooking {
	public static ArrayList<Movie> MovieList = new ArrayList<Movie>();
	public static Scanner sc = new Scanner(System.in);
	public static int totalPrice = 0;

	public static void main(String[] args) {
		System.out.println("====영화 티켓 예매 프로그램====");
		String menu = "";
		while (!menu.equals("5")) {
			System.out.println("1.영화 등록 2.영화 예매 3.예매 취소 4.전체 상영 목록 조회 5.종료");
			menu = sc.nextLine();
			switch (menu) {
			case "1":
				System.out.print("등록할 영화 제목 입력: ");
				String title = sc.nextLine();
				System.out.print("영화 가격 입력: ");
				int price = Integer.parseInt(sc.nextLine());
				System.out.print("잔여 좌석 수 입력: ");
				int seat = Integer.parseInt(sc.nextLine());

				MovieList.add(new Movie(title, price, seat));
				break;
			case "2":
				System.out.print("예매할 영화 입력: ");
				String watch = sc.nextLine();
				System.out.print("예매할 매수 입력: ");
				int count = Integer.parseInt(sc.nextLine());
				boolean isWatch = false;

				for (Movie movie : MovieList) {
					if (watch.equals(movie.getTitle())) {
						isWatch = true;
						if (movie.getTotalSeats() >= count) {
							System.out.println("예매가 완료되었습니다");
							movie.setTotalSeats(movie.getTotalSeats() - count);
							totalPrice = count * movie.getPrice();
							System.out.println("총 결제 금액: " + totalPrice + "원" + " 남은 좌석: " + movie.getTotalSeats());
						} else {
							System.out.println("좌석이 부족합니다");
						}
						break;
					}
					
				}
				if (!isWatch) {
					System.out.println("없는 영화입니다");
				}
				break;
			case "3":
				System.out.print("예매 취소할 영화 입력: ");
				String cancelMovie = sc.nextLine();
				System.out.print("취소할 매수 입력: ");
				int cancelSeat = Integer.parseInt(sc.nextLine());
				boolean isCancle = false;

				for (Movie movie : MovieList) {
					if (cancelMovie.equals(movie.getTitle())) {
						System.out.println("예매가 취소되었습니다");
						movie.setTotalSeats(movie.getTotalSeats() + cancelSeat);
						isCancle = true;
						break;
					}
				}

				if (!isCancle) {
					System.out.println("없는 영화입니다");
				}
				break;
			case "4":
				for (Movie movie : MovieList) {
					System.out.println(movie);
				}
				break;
			case "5":
				System.out.println("영화 티켓 예매 프로그램 종료");
				break;
			default:
				System.out.println("1 ~ 5 사이의 숫자만 입력하세요");
				break;
			}

		}

	}

}
