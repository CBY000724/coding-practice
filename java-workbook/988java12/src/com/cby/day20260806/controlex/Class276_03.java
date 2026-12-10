package com.cby.day20260806.controlex;

public class Class276_03 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("Enter a month(1-12): ");
		int month = Integer.parseInt(sc.nextLine());
		switch (month) {
		case 3:
		case 4:
		case 5:
			System.out.println("It's spring");
			break;
		case 6:
		case 7:
		case 8:
			System.out.println("It's summer");
			break;
		case 9:
		case 10:
		case 11:
			System.out.println("It's fall");
			break;
		case 12:
		case 1:
		case 2:
			System.out.println("It's winter");
			break;
		default:
			System.out.println("Invalid input");
			break;
		}

		sc.close();

	}

}
