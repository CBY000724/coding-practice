package com.cby.day20260806.controlex;

public class Class271_07 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("Enter a command (start, stop, pause): ");
		String command = sc.nextLine();
		
		if(command.equals("start")) {
			System.out.println("Starting the program");
		}else if(command.equals("stop")){
			System.out.println("Stopping the program");
		}else if(command.equals("pause")) {
			System.out.println("Pausing the program");
		}else {
			System.out.println("Invalid command");
		}
		
		sc.close();

	}

}
