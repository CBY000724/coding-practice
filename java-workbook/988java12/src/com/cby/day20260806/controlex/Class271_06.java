package com.cby.day20260806.controlex;

public class Class271_06 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		System.out.print("Enter a number between 1 and 3: ");
		int num = Integer.parseInt(sc.nextLine());
		if(num == 1) {
			System.out.println("You entered 1");
		} else if (num == 2) {
			System.out.println("You entered 2");
		} else if (num == 3) {
			System.out.println("You entered 3");
		} else {
			System.out.println("Invalid input");
		}
		
		sc.close();

	}

}
