package com.cby.day20260807.controller.preview;

public class EntranceFee {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		
		while (true) {
			System.out.print("1.대인 2.청소년 3.소인/경로 4.종료");
			String age = sc.nextLine();
			
			if(age.equals("4")) {
				System.out.println("프로그램을 종료합니다.");
				break;
			}

			switch (age) {
			case "1":
				System.out.print("1.주간권 2.오후권 3.윈터야간권 4.2일권");
				String time = sc.nextLine();
				switch (time) {
				case "1":
					System.out.println("46,000원 입니다");
					break;
				case "2":
					System.out.println("38,000원 입니다");
					break;
				case "3":
					System.out.println("20,000원 입니다");
					break;
				case "4":
					System.out.println("74,000원 입니다");
					break;
				}
				break;
			case "2":
				System.out.print("1.주간권 2.오후권 3.윈터야간권 4.2일권");
				time = sc.nextLine();
				switch (time) {
				case "1":
					System.out.println("39,000원 입니다");
					break;
				case "2":
					System.out.println("32,000원 입니다");
					break;
				case "3":
					System.out.println("17,000원 입니다");
					break;
				case "4":
					System.out.println("62,000원 입니다");
					break;
				}
			case "3":
				System.out.print("1.주간권 2.오후권 3.윈터야간권 4.2일권");
				time = sc.nextLine();
				switch (time) {
				case "1":
					System.out.println("36,000원 입니다");
					break;
				case "2":
					System.out.println("29,000원 입니다");
					break;
				case "3":
					System.out.println("16,000원 입니다");
					break;
				case "4":
					System.out.println("58,000원 입니다");
					break;
				}
			default:
				System.out.println("잘못된 숫자 입력");
			}

		}
	

	}

}
