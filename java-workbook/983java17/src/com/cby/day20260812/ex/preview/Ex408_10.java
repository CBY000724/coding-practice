package com.cby.day20260812.ex.preview;

public class Ex408_10 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		String color = "빨강";
		int brightness = 50;
		
		System.out.print("원하는 색상 입력(빨강/노랑/파랑): ");
		String colorInput = sc.nextLine();
		
		if(colorInput.equals("빨강") || colorInput.equals("노랑") || 
				colorInput.equals("파랑")) {
			color = colorInput;
		} else {
			System.out.println("잘못된 색상입니다");
		}
			
		
		System.out.print("원하는 밝기 입력(0~100): ");
		int brightnessInput = Integer.parseInt(sc.nextLine());
		
		if(brightnessInput >= 0 && brightnessInput <= 100) {
			
			while(brightness < brightnessInput) {
				brightness++;
			}
			
			while(brightness > brightnessInput) {
				brightness--;
			}
		} else {
			System.out.println("밝기 범위를 벗어난 숫자입니다");
		}
		
		System.out.println("현재 색상은 "+color+" 밝기는 "+brightness+"이다");
		
		sc.close();

	}

}
