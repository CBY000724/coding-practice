package com.cby.day20260813.exex;

public class Ex413_10 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		String color = "빨강";
		int brightness = 50;

		System.out.print("원하는 전구색 입력(빨강, 노랑, 파랑): ");
		String colorInput = sc.nextLine();
		if (colorInput.equals("빨강") || colorInput.equals("노랑") || colorInput.equals("파랑")) {
			color = colorInput;
		} else {
			System.out.println("올바른 전구색을 입력하세요");
		}

		System.out.print("원하는 전구 밝기 입력(0 ~ 100): ");
		int brightnessInput = Integer.parseInt(sc.nextLine());
		if (brightnessInput >= 0 && brightnessInput <= 100) {
			while (brightness != brightnessInput) {
				if (brightness > brightnessInput) {
					brightness--;
				} else {
					brightness++;
				}
			}
		} else {
			System.out.println("0 ~ 100 사이의 숫자를 입력하세요");

		}
		System.out.println(String.format("현재 색상은 %s 밝기는 %d이다", color, brightness));
		
		sc.close();
	}

}
