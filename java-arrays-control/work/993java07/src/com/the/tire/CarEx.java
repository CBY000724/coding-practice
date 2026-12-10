package com.the.tire;
import com.the.dto.*;

public class CarEx {

	public static void main(String[] args) {
		Car car = new Car();
		car.color = "빨강";
		car.company = "현대";
		car.maxSpeed = 40;
		car.tire.company = "금호타이어";
		car.tire.mileage = 20;
		car.tire.price = 4000;
		
		System.out.println(car.color);
		System.out.println(car.tire.company);
		
		//Car newCar = car; // 같은 데이터 주소복사
		Car newCar = new Car();
		newCar.color = car.color;
		newCar.tire.company = car.tire.company;
		newCar.tire.price = car.tire.price;
		newCar.tire.mileage = car.tire.mileage;
		
		//newCar.tire = car.tire; //주소만 복사됨, 잘 분리되어 있다가 합쳐짐, 이렇게 쓰면 안됨
	}

}
