package com.cby.day20260820.ex;

import java.util.ArrayList;
import java.util.Scanner;

import com.cby.day20260820.classex.Books;

public class BookManagement {
	public static ArrayList<Books> BookList = new ArrayList<Books>();
	public static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("=====도서 관리 시스템=====");
		String menu = "";
		while (!menu.equals("5")) {
			System.out.println("1.도서 등록 2.도서 대출 3.도서 반납 4.전체 도서 목록 조회 5.종료");
			menu = sc.nextLine();
			switch (menu) {
			case "1":
				System.out.print("등록할 도서 입력: ");
				String book = sc.nextLine();
				System.out.print("저자 입력: ");
				String author = sc.nextLine();

				BookList.add(new Books(book, author, false));
				break;
			case "2":
				System.out.print("대출할 도서 입력: ");
				String borrow = sc.nextLine();
				boolean isFindBorrow = false;
				
				for (Books list : BookList) {
					if (borrow.equals(list.getTitle())) {
						isFindBorrow = true;
						if (!list.isBorrowed()) {
							System.out.println("대출이 완료되었습니다");
							list.setBorrowed(true);
						} else {
							System.out.println("이미 대출중인 책입니다");
						}
						break;
					}
				}
				if(!isFindBorrow) {
					System.out.println("등록되지 않거나 잘못된 도서입니다");
				}
				break;
			case "3":
				System.out.print("반납할 도서 입력: ");
				String ret = sc.nextLine();
				boolean isFindBook = false;

				for (Books list : BookList) {
					if (ret.equals(list.getTitle())) {
						isFindBook = true;

						if (!list.isBorrowed()) {
							System.out.println("이미 반납된 도서입니다");
						} else {
							System.out.println("반납되었습니다");
							list.setBorrowed(false);
						}
						break;
					}
				}
				if(!isFindBook) {
					System.out.println("등록되지 않거나 잘못된 도서입니다");
				}
				break;
			case "4":
				for (Books list : BookList) {
					String status = list.isBorrowed()?"대출 중":"대출 가능";
					System.out.println(("제목: " + list.getTitle() + " | 저자: " +
					list.getAuthor() + " | 상태: " +status));
				}
				break;
			case "5":
				System.out.println("프로그램 종료");
				break;
			default:
				System.out.println("1 ~ 5를 입력해주세요");
				break;

			}
		}
	}

}
