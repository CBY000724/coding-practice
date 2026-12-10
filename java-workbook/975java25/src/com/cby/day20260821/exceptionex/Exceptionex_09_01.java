package com.cby.day20260821.exceptionex;

public class Exceptionex_09_01 {

	public static void main(String[] args) {
		for(int i = 3;i>=-3;i--) {
			try {
				int a = 5 / i;
				System.out.println(i);
			} catch(ArithmeticException e) {
				e.printStackTrace();
				System.out.println("0으로 나눌수 없습니다.");
			} catch(Exception e) {
				e.printStackTrace();
				System.out.println("알수 없는 예외");
			} finally {
				System.out.println(i+"작업을 완료하였습니다.");
			}
		}

	}

}
