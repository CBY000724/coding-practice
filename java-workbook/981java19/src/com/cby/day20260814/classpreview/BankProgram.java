package com.cby.day20260814.classpreview;

public class BankProgram {
	public static String name = "홍길동";
	public static int account = 0;

	public static void deposit(int amount) {
		if (amount > 0) {
			account = account + amount;
			System.out.println(amount + "원이 입금되었습니다.");
		} else {
			System.out.println("0이하 금액은 입금할수 없습니다.");
		}
	}

	public static void withdraw(int amount) {
		if (amount > 0) {
			account = account - amount;
			System.out.println(amount + "원이 출금되었습니다.");
		} else {
			System.out.println("0이하 금액은 출금할수 없습니다.");
		}
	}

	public static void printBalance() {
		System.out.println("---------------------------");
		
		System.out.println("계좌 :" + name + "현재 금액: " + account);
		System.out.println("---------------------------");
	}

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		String input = "";
		while (!input.equals("4")) {
			System.out.println("1.입금 2.출금 3.계좌정보 4.종료");
			input = sc.nextLine();
			switch (input) {
			case "1":
				System.out.println("입금할 금액은?");
				int inputMoney = Integer.parseInt(sc.nextLine());
				deposit(inputMoney);
				break;
			case "2":
				System.out.println("출금할 금액은?");
				inputMoney = Integer.parseInt(sc.nextLine());
				withdraw(inputMoney);
				break;
			case "3":
				printBalance();
				break;
			case "4":
				System.out.println("프로그램 종료");
				break;
			default:
				System.out.println("잘못된 입력");
				break;

			}
		}

		sc.close();

	}

}
