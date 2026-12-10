package com.cby.day20260818.classex;

class User {
	public static final String BANK_NAME = "A BANK";
	String name = "";
	int account = 0;

	public User(String name) {
		this.name = name;
	}

	public void deposit(int amount) {
		if (amount > 0) {
			account = account + amount;
			System.out.println(amount + "원이 입금되었습니다.");
		} else {
			System.out.println("0이하 금액은 입금할수 없습니다.");
		}
	}

	public void withdraw(int amount) {
		if (amount > 0) {
			account = account - amount;
			System.out.println(amount + "원이 출금되었습니다.");
		} else {
			System.out.println("0이하 금액은 출금할수 없습니다.");
		}
	}

	public void printBalance() {
		System.out.println("---------------------------");

		System.out.println("계좌 :" + name + "현재 금액: " + account);
		System.out.println("---------------------------");
	}

}

public class BankProgram {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		User user1 = new User("홍길동");
		User user2 = new User("홍길남");
		User user3 = new User("홍길순");

		String input = "";

		while (!input.equals("4")) {
			System.out.println("1.입금 2.출금 3.계좌정보 4.종료");
			input = sc.nextLine();

			if (input.equals("1") || input.equals("2") || input.equals("3")) {
				System.out.print("계좌 선택 1.홍길동 2.홍길남 3.홍길순");
				String select = sc.nextLine();
				User target = null;
				if (select.equals("1")) {
					target = user1;
				} else if (select.equals("2")) {
					target = user2;
				} else if (select.equals("3")) {
					target = user3;
				} else {
					System.out.println("잘못된 선택");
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
				default:
					System.out.println("잘못된 입력");
					break;
				}
			}

		}
		System.out.println("프로그램 종료");
		sc.close();
	}
}
