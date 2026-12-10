package com.cby.day20260818.classex;

public class Book {
	// 클래스 필드(public 추가)
	public static int totalBooks = 0;
	
	// 인스턴스 필드
	public String title;
	public String author;
	
	// 정적 블록
	static {
		System.out.println("책 클래스가 로드되었습니다!");
	}
	
	// 생성자
	public Book(String title, String author) {
		this.title = title;
		this.author = author;
		totalBooks++;
	}
	
	// 클래스 메소드
	public static void printTotalBooks() {
		System.out.println("전체 책 수: "+totalBooks);
	}
	
	// 인스턴스 메소드
	public void displayInfo() {
		System.out.println("제목: "+title+", 저자: "+author);
	}
}
