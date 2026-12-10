package com.cby.day20260806.controlex;

public class ClassStart10 {

	public static void main(String[] args) {
		// %연산자
		// 1. 어떤수에 배수를 찾을때 사용
//		int number1 = 231235;
//		int number2 = 5;
//		if (number1 % number2 == 0) {
//			System.out.println(number1 + "는 " + number2 + "의배수");
//		} else {
//			System.out.println(number1 + "는 " + number2 + "의배수가 아님");
//		}
		
		// 2. 어떤수가 홀수인지 짝수인지 찾을때 사용
//		int number = 12;
//		if (number % 2 == 0) {
//			System.out.println(number+"는 짝수");
//		} else {
//			System.out.println(number+"는 홀수");
//		}
		
		// 3. 약수를 구할때 사용
		// 나누어 떨어지는 수를 약수라 한다
//		int number = 4;
//		
//		if(number % 1 == 0) {
//			System.out.println("1은 "+number+"의 약수");
//		}
//		if(number % 2 == 0) {
//			System.out.println("2은 "+number+"의 약수");
//		}
//		if(number % 3 == 0) {
//			System.out.println("3은 "+number+"의 약수");
//		}
//		if(number % 4 == 0) {
//			System.out.println("4은 "+number+"의 약수");
//		}
		
		// 4. 잔돈 계산할때 사용
//		int number = 5700;
//		//천원짜리 몇장과 잔돈으로 출력해보자.
//		int a = number / 1000;
//		int b = number % 1000;
//		int c = b / 500;
//		int d = (b % 500) / 100;
//		System.out.println(String.format("천원짜리: %d장, 500원짜리: %d개, 100원짜리: %d개",a, c, d));
//		
		//5. 초를 이용해서 시분초 구하기
		// 1시간 = 3600초
		// 1분 = 60초
		int totalSecond = 10000;
		int hour = totalSecond / 3600;
		int a = totalSecond % 3600;
		int min = a / 60;
		int sec = a % 60;
		System.out.println(String.format("%d시간 %d분 %d초",hour,min,sec));
		
		
		

	}
}
