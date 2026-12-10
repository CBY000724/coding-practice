package com.cby.day20260806.controlex;

public class Class276_05 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("Enter and alphabet: ");
		String alphabet = sc.nextLine();

		switch (alphabet) {
		case "a":
		case "A":
			System.out.println("You entered A");
			break;
		case "b":
		case "B":
			System.out.println("You entered B");
			break;
		default:
			System.out.println("Invalid input");
			break;
		}
		
		sc.close();

	}

}
