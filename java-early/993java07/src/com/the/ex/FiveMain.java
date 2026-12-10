package com.the.ex;

public class FiveMain {

	public static void main(String[] args) {
		Chair ch = new Chair();
		ch.brand = "시디즈";
		ch.color = "black";
		ch.price = 60;
		System.out.println(String.format("브랜드: %s, 색상: %s, 가격: %d만원", ch.brand, ch.color, ch.price));
		
		Handphone hp1 = new Handphone();
		hp1.maker = "삼성";
		hp1.name = "갤럭시 S24 FE";
		hp1.memory = 256;
		System.out.println(String.format("제조사: %s, 모델명: %s, 메모리: %dGB", hp1.maker, hp1.name, hp1.memory));
		
		NewCar car = new NewCar();
		car.brand = "페라리";
		car.model = "488";
		car.year = 2019;
		System.out.println(String.format("브랜드: %s, 모델: %s, 연식: %d년형", car.brand, car.model, car.year));
		
		Student id = new Student();
		id.name = "김철수";
		id.age = 5;
		id.height = 120.6;
		System.out.println(String.format("이름: %s, 나이: %d, 키: %.1fcm", id.name, id.age, id.height));
		
		Dog dog = new Dog();
		dog.name = "흰둥이";
		dog.color = "white";
		dog.age = 2;
		System.out.println(String.format("이름: %s, 색: %s, 나이: %d살", dog.name, dog.color, dog.age));

		
		
		
	}

}
