package com.cby.day20260812.controllerex;

public class Controller346_07 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		String menu = "";
		String time = "";
		int money = 0;
		int count = 0;
		int adultCount = 0;
		int youthCount = 0;
		int childCount = 0;

		while (!menu.equals("4")) {
			System.out.println("1.대인 2.청소년 3.소인/경로 4.종료 5.초기화");
			menu = sc.nextLine();

			switch (menu) {
			case "1":
				System.out.println("인원수 입력");
				count = Integer.parseInt(sc.nextLine());
				adultCount = adultCount + count;
				
				System.out.println("1.주간권 2.오후권 3.윈터야간권 4.2일권");
				time = sc.nextLine();
				switch (time) {
				case "1":
					money = money + 46000 * count;
					System.out.println(money);
					break;
				case "2":
					money = money + 38000 * count;
					System.out.println(money);
					break;
				case "3":
					money = money + 20000 * count;
					System.out.println(money);
					break;
				case "4":
					money = money + 74000 * count;
					System.out.println(money);
					break;
				default:
					System.out.println("잘못된 숫자 입력");
					break;
				}
				break;
			case "2":
				System.out.println("인원수 입력");
				count = Integer.parseInt(sc.nextLine());
				youthCount = youthCount + count;
				
				System.out.println("1.주간권 2.오후권 3.윈터야간권 4.2일권");
				time = sc.nextLine();
				switch (time) {
				case "1":
					money = money + 39000 * count;
					System.out.println(money);
					break;
				case "2":
					money = money + 32000 * count;
					System.out.println(money);
					break;
				case "3":
					money = money + 17000 * count;
					System.out.println(money);
					break;
				case "4":
					money = money + 62000 * count;
					System.out.println(money);
					break;
				default:
					System.out.println("잘못된 숫자 입력");
					break;
				}
				break;
			case "3":
				System.out.println("인원수 입력");
				count = Integer.parseInt(sc.nextLine());
				childCount = childCount + count;
				
				System.out.println("1.주간권 2.오후권 3.윈터야간권 4.2일권");
				time = sc.nextLine();
				switch (time) {
				case "1":
					money = money + 36000 * count;
					System.out.println(money);
					break;
				case "2":
					money = money + 29000 * count;
					System.out.println(money);
					break;
				case "3":
					money = money + 16000 * count;
					System.out.println(money);
					break;
				case "4":
					money = money + 58000 * count;
					System.out.println(money);
					break;
				default:
					System.out.println("잘못된 숫자 입력");
					break;
				}
				break;
			case "4":
				System.out.println("종료합니다");
				System.out.println("대인 "+adultCount+"명");
				System.out.println("청소년 "+youthCount+"명");
				System.out.println("소인 "+childCount+"명");
				System.out.println("금액 "+money+"원");
				break;
			case "5":
				System.out.println("초기화 됩니다");
				money = 0;
				adultCount = 0;
				youthCount = 0;
				childCount = 0;
				break;
			}
		}
		sc.close();

	}

}