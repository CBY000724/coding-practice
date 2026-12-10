package com.cby.day20260804.logic.preview;

public class Logic287_05 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("나이 입력: ");
		int age = Integer.parseInt(sc.nextLine());
		System.out.print("교통 카드 true or false: ");
		Boolean card = Boolean.parseBoolean(sc.nextLine());
		
		if (age <= 15) {
			if (card == true) {
			System.out.println("버스요금은 1200원 입니다.");
			} else
			System.out.println("버스요금은 1300원 입니다.");
		} else if (age > 15) {
			if (card == true) {
				System.out.println("버스요금은 1500원 입니다");
			} else {
				System.out.println("버스요금은 1600원 입니다");
		}
//		int fare;
//
//		if (age <= 15) {
//			fare = 1300;
//		} else {
//			fare = 1600;
//		}
//
//		// 2. 교통카드 사용 시 100원 할인 (card가 true일 때)
//		if (card) {
//			fare = fare - 100;
//		}
//
//		// 3. 최종 요금 단 1번만 출력
//		System.out.println("버스요금은 " + fare + "원 입니다.");

		sc.close();
	}

}
}
