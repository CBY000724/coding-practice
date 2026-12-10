package com.cby.day20260806.controlex;

public class Class276_02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("Enter a number between 1 and 3: ");
		int num = Integer.parseInt(sc.nextLine());

		switch (num) {
		case 1:
			System.out.println("You entered 1");
			break;
		case 2:
			System.out.println("You entered 2");
			break;
		case 3:
			System.out.println("You entered 3");
			break;
		default:
			System.out.println("Invalid input");
			break;
		}
		
		sc.close();

	}

}
