package com.cby.day20260812.controller.preview;
import java.util.Random;

public class Controller349_08 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		Random random = new Random();
		int com = random.nextInt(30) + 1;
		int count = 0;
		
		while(true) {
			System.out.print("숫자 입력: ");
			int user = Integer.parseInt(sc.nextLine());
			count++;
			if(user > com) {
				System.out.println("더 작은 숫자입니다");
			} else if(user < com) {
				System.out.println("더 큰 숫자입니다");
			} else {
				System.out.println(String.format("정답입니다. %d회 도전",count));
				break;
			}
		}
		
		sc.close();
	}

}
