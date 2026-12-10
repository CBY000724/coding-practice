package com.cby.day20260806.controlex;

public class Class290_06 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("먹은 식사 입력(밥 or 빵): ");
		String food = sc.nextLine();

		// a.
		if (food.equals("밥")) {
			System.out.println("밥을 먹었음");
		}

		// b.
		if (food.equals("빵")) {
			System.out.println("빵을 먹었음");
		} else {
			System.out.println("밥을 먹었음");
		}

		// c.
		if (food.equals("밥")) {
			System.out.println("밥을 먹었음");
		} else if(food.equals("빵")) {
			System.out.println("빵을 먹었음");
		} else {
			System.out.println("아무것도 먹지 않음");
		}
		
		// d.
		if (food.equals("밥")) {
			System.out.print("후식을 선택하세요(국 or 아이스크림): ");
			String dessert = sc.nextLine();

			if ("국".equals(dessert) || "아이스크림".equals(dessert)) {
				System.out.println("식사: 밥, 후식: " + dessert);
			} else {
				System.out.println("잘못된 후식 입력");
			}
		} else if (food.equals("빵")) {
			System.out.print("후식을 선택하세요(우유 or 커피): ");
			String dessert = sc.nextLine();

			if ("우유".equals(dessert) || "커피".equals(dessert)) {
				System.out.println("식사: 빵, 후식: " + dessert);
			} else {
				System.out.println("잘못된 후식 입력");
			}
		} else {
			System.out.println("잘못된 식사 입력");
		}
		
		sc.close();

		
		
	}

}
