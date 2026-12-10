package com.cby.day20260814.classpreview;

class Upgrade {
	String name = "";
	int account = 0;

	public Upgrade(String name) {
		this.name = name;
	}

	public void deposit(int amount) {
		if (amount > 0) {
			account = account + amount;
			System.out.println(name + "님의 계좌에 " + amount + "원이 입금되었습니다.");
		} else {
			System.out.println("0이하 금액은 입금할수 없습니다.");
		}
	}

	public void withdraw(int amount) {
		if (amount > 0) {
			account = account - amount;
			System.out.println(name + "님의 계좌에 " + amount + "원이 출금되었습니다.");
		} else {
			System.out.println("0이하 금액은 출금할수 없습니다.");
		}
	}

	public void printBalance() {
		System.out.println("---------------------------");
		System.out.println("계좌주 :" + name + "현재 금액: " + account);
		System.out.println("---------------------------");
	}
}

public class BankProgramUpgrade {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		Upgrade user1 = new Upgrade("홍길동");
		Upgrade user2 = new Upgrade("홍길남");
		Upgrade user3 = new Upgrade("홍길순");

		String input = "";
		while (!input.equals("4")) {
			System.out.println("1.입금 2.출금 3.계좌정보 4.종료");
			input = sc.nextLine();

			if (input.equals("1") || input.equals("2") || input.equals("3")) {
				System.out.println("계좌를 선택하세요 (1.홍길동 2.홍길남 3.홍길순)");
				System.out.print("계좌 선택: ");
				String select = sc.nextLine();
				// 1. 선택한 사용자에 따라 target 연결
				Upgrade target = null;
				if (select.equals("1"))
					target = user1;
				else if (select.equals("2"))
					target = user2;
				else if (select.equals("3"))
					target = user3;
				else {
					System.out.println("잘못된 계좌 선택입니다.");
					continue;
				}
				switch (input) {
				case "1":
					System.out.println("입금할 금액은?");
					int inputMoney = Integer.parseInt(sc.nextLine());
					target.deposit(inputMoney);
					break;
				case "2":
					System.out.println("출금할 금액은?");
					inputMoney = Integer.parseInt(sc.nextLine());
					target.withdraw(inputMoney);
					break;
				case "3":
					target.printBalance();
					break;
				case "4":
					System.out.println("프로그램 종료");
					break;
				default:
					System.out.println("잘못된 입력");
					break;

				}
			}

		}
		sc.close();
	}
}
