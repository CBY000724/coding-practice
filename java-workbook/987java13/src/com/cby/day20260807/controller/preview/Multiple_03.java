package com.cby.day20260807.controller.preview;

import java.util.Arrays;

public class Multiple_03 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		int a[] = new int[1000];

		// 1부터 1000까지 배열에 채우고 검사
		for (int i = 0; i < a.length; i++) {
			a[i] = i + 1; // 1 ~ 1000 저장

			int temp = a[i]; // 자릿수 쪼개기용 변수
			int count = 0; // 박수 횟수 세기

			// 숫자가 0이 될 때까지 각 자릿수를 하나씩 검사
			while (temp > 0) {
				int digit = temp % 10; // 맨 뒷자리 숫자 꺼내기

				// 꺼낸 자릿수가 3, 6, 9 인지 확인
				if (digit == 3 || digit == 6 || digit == 9) {
					count++;
				}

				temp = temp / 10; // 맨 뒷자리 잘라내기
			}

			// 박수 결과 출력
			if (count == 0) {
				System.out.print(a[i]); // 3, 6, 9가 없으면 그냥 숫자 출력
			} else {
				for (int k = 0; k < count; k++) {
					System.out.print("짝"); // 박수 개수만큼 출력
				}
			}

			// 쉼표 구분
			if (i < a.length - 1) {
				System.out.print(",");
				
			}
		}
		
		sc.close();

	}

}
