package com.cby.day20260820.ex;

import java.util.ArrayList;
import java.util.Scanner;

import com.cby.day20260820.classex.Students;

public class StudentScore {
	public static ArrayList<Students> StudentList = new ArrayList<Students>();

	public static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("==학생관리 프로그램==");
		String inputScore = "";

		while (!inputScore.equals("4")) {
			System.out.println("1.학생 등록 2.점수 입력 3.성적표 출력 4.종료 >>");
			inputScore = sc.nextLine();
			switch (inputScore) {
			case "1":
				System.out.print("등록할 학생 이름 입력: ");
				String name = sc.nextLine();

				StudentList.add(new Students(name, 0, 0, 0, 0));
				break;
			case "2":
				System.out.print("점수를 입력할 학생 이름 입력: ");
				String targetName = sc.nextLine();

				boolean isFind = false;
				for (Students student : StudentList) {
					if (student.getName().equals(targetName)) {
						System.out.print("국어점수 입력: ");
						int inputKorean = Integer.parseInt(sc.nextLine());
						System.out.print("영어점수 입력: ");
						int inputEnglish = Integer.parseInt(sc.nextLine());
						System.out.print("수학점수 입력: ");
						int inputMath = Integer.parseInt(sc.nextLine());
						if((inputKorean >= 0 && inputKorean <= 100) &&
								(inputEnglish >= 0 && inputEnglish<= 100) &&
								(inputMath>= 0 && inputMath<= 100)) {
							student.setKorean(inputKorean);
							student.setEnglish(inputEnglish);
							student.setMath(inputMath);
							student.setAverage((inputKorean + inputEnglish + inputMath) / 3.0);
						} else {
							System.out.println("0 ~ 100 사이의 숫자를 입력하세요");
						}
						isFind = true;
						break;
					}
				}
				if (!isFind) {
					System.out.println("해당 이름의 학생을 찾을수 없습니다");
				}
				break;
			case "3":
//				for (int i = 0; i < StudentList.size(); i++) {
//					System.out.println((StudentList.get(i)));
//				}
				for (Students list : StudentList) {
					System.out.println(list);
				}
				break;
			case "4":
				System.out.println("학생관리 프로그램을 종료합니다");
				break;
			default:
				System.out.println("잘못된 입력 입니다. 1 ~ 4를 입력해주세요");
				break;
			}

		}
		
		sc.close();

	}

}
