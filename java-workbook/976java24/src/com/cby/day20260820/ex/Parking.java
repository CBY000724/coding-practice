package com.cby.day20260820.ex;

import java.util.ArrayList;
import java.util.Scanner;

import com.cby.day20260820.classex.Car;

public class Parking {
	public static ArrayList<Car> CarList = new ArrayList<>();
	public static Scanner sc = new Scanner(System.in);
	public static int totalCount = 0;
	public static int price = 5000;

	public static void main(String[] args) {
		System.out.println("===주차장 정산 시스템===");
		String menu = "";

		while (!menu.equals("4")) {
			System.out.print("1.입차 등록 2.출차 정산 3.현재 주차 차량 목록 조회 >> ");
			menu = sc.nextLine();
			switch (menu) {
			case "1":
				System.out.print("차량번호 입력: ");
				String num = sc.nextLine();
				System.out.print("입차시간 입력: ");
				int time = Integer.parseInt(sc.nextLine());

				CarList.add(new Car(num, time, true));
				break;
			case "2":
				System.out.print("차량번호 입력: ");
				String outNum = sc.nextLine();
				System.out.print("출차시간 입력: ");
				int outTime = Integer.parseInt(sc.nextLine());
				boolean isCar = false;

				for (Car out : CarList) {
					if (outNum.equals(out.getCarNumber())) {
						isCar = true;
						out.setParked(false);
						totalCount = outTime - out.getEntryTime();
						System.out.println(String.format("총 주차 시간: %d시간, 요금: %d원", totalCount, price * totalCount));
						break;
					}
					
				}
				if (!isCar) {
					System.out.println("없는 차량 번호입니다");
				}
				break;
			case "3":
				for (Car list : CarList) {
					if(list.isParked()) {
					System.out.println(list);
					}
				}
				break;
			case "4":
				System.out.println("주차장 정산 시스템 종료");
				break;
			default:
				System.out.println("잘못된 숫자 입력");
				break;
			}
		}
		sc.close();
	}

}
