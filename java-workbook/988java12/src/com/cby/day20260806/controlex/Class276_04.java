package com.cby.day20260806.controlex;

public class Class276_04 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("Enter numbers: ");
		double num1 = Double.parseDouble(sc.nextLine());
		System.out.print("Enter numbers: ");
		double num2 = Double.parseDouble(sc.nextLine());
		System.out.print("Enter and operation (+, -, *, /): ");
		String operator = sc.nextLine();
		switch (operator) {
		case "+":
			System.out.println("Result: " + (num1 + num2));
			break;
		case "-":
			System.out.println("Result: " + (num1 - num2));
			break;
		case "*":
			System.out.println("Result: " + (num1 * num2));
			break;
		case "/":
			if (num2 != 0) {
				System.out.println("Result: " + (num1 / num2));
			} else {
				System.out.println("Cannot divide by zero");
			}
			break;
		default:
			System.out.println("Invalid operator");
		}
		
		sc.close();
	}

}
