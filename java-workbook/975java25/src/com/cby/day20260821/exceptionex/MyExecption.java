package com.cby.day20260821.exceptionex;

public class MyExecption {
	public static void main(String[] args) {
		// 프로그램 에러 런타임 에러, 컴파일에러
		// 컴파일에러 int a = 10.4; 문법적오류 프로그램 실행전 컴파일러가 잡아줌
		// 런타임 에러 int a = Integer.parseInt(new java.util.Scanner(System.in).nextLine());
		// 런타임 에러는 예외처리를 통해 종료되지 않고 계속 동작하게 할수 있다.
		// 예외처리 방법: try catch finally를 사용
		
		try { //예외 발생 가능 부분을 중괄호로 묶는다.
			// int b = 10 / 0;
			System.out.println("정수 입력>>");
			int a = Integer.parseInt(new java.util.Scanner(System.in).nextLine());
			System.out.println("프로그램종료");
		} catch(NumberFormatException e) { // 발생한 예외 종료에 맞춰 처리함
			System.out.println("숫자만 입력하세요");
			//e.printStackTrace(); <-경고문 출력
		} catch(ArithmeticException e) {
			System.out.println("0으로 나눌수 없습니다.");
		} catch(Exception e) {
			System.out.println("예외 발생");
		} finally { // 예외 유무 관계없이 실행
			System.out.println("무조건 실행");
		}

	}

}
