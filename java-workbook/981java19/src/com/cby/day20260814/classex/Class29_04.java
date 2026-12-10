package com.cby.day20260814.classex;

class Cat {
	public String name;
	public int age;

	public Cat(String name, int age) {
		this.name = name;
		this.age = age;
	}

}

public class Class29_04 {
	public static int intFunc(int num) {
		System.out.println(num);
		num = num + 100;
		return num;
	}

	public static double doubleFunc(double num) {
		System.out.println(num);
		num = num * 2;
		return num;
	}

	public static String stringFunc(String str) {
		System.out.println(str);
		str = str + "!!";
		return str;
	}

	public static Cat catFunc(Cat cat) {
		System.out.println("catFunc - 받은 고양이: " + cat.name + "(" + cat.age + "살)");
		cat.age = cat.age + 1;
		return cat;
	}

	public static int[] intArrFunc(int[] arr) {
		System.out.print("intArrFunc - 받은 배열: [");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]);
			if (i < arr.length - 1)
				System.out.print(", ");
		}
		System.out.println("]");

		for (int i = 0; i < arr.length; i++) {
			arr[i] += 10;
		}
		return arr;
	}

	public static Cat[] catArrFunc(Cat[] cats) {
		System.out.print("catArrFunc - 받은 고양이들: [");
		for (int i = 0; i < cats.length; i++) {
			System.out.print(cats[i].name + "(" + cats[i].age + "살)");
			if (i < cats.length - 1)
				System.out.print(", ");
		}
		System.out.println("]");

		for (Cat cat : cats) {
			cat.age += 1;
		}
		return cats;
	}

	public static void main(String[] args) {
		System.out.println("=== 메소드 테스트 시작 ===\n");
		// 1. intFunc 테스트
		System.out.println("1. intFunc 호출:");
		int intResult = intFunc(50);
		System.out.println("메인에서 받은 결과: " + intResult + "\n");
		// 2. doubleFunc 테스트
		System.out.println("2. doubleFunc 호출:");
		double doubleResult = doubleFunc(3.14);
		System.out.println("메인에서 받은 결과: " + doubleResult + "\n");
		// 3. stringFunc 테스트
		System.out.println("3. stringFunc 호출:");
		String stringResult = stringFunc("안녕");
		System.out.println("메인에서 받은 결과: " + stringResult + "\n");
		// 4. catFunc 테스트
		System.out.println("4. catFunc 호출:");
		Cat myCat = new Cat("나비", 2);
		Cat catResult = catFunc(myCat);
		System.out.println("메인에서 받은 결과: " + catResult.name + "(" + catResult.age + "살)\n");
		// 5. intArrFunc 테스트
		System.out.println("5. intArrFunc 호출:");
		int[] intArray = { 1, 2, 3, 4, 5 };
		int[] intArrResult = intArrFunc(intArray);
		System.out.print("메인에서 받은 결과: [");
		for (int i = 0; i < intArrResult.length; i++) {
			System.out.print(intArrResult[i]);
			if (i < intArrResult.length - 1)
				System.out.print(", ");
		}
		System.out.println("]\n");
		// 6. catArrFunc 테스트
		System.out.println("6. catArrFunc 호출:");
		Cat[] catArray = { new Cat("나비", 2), new Cat("망치", 3), new Cat("초코", 1) };
		Cat[] catArrResult = catArrFunc(catArray);
		System.out.print("메인에서 받은 결과: [");
		for (int i = 0; i < catArrResult.length; i++) {
			System.out.print(catArrResult[i].name + "(" + catArrResult[i].age + "살)");
			if (i < catArrResult.length - 1)
				System.out.print(", ");
		}
		System.out.println("]");

		System.out.println("\n=== 모든 메소드 테스트 완료 ===");
	}

}
