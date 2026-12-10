package com.cby.day20260818.classex;

public class Gear {
	int speed = 0;
	int gear = 0;

	public void speedUp() {
		if(this.speed < 100) {
			this.speed = this.speed + 10;
		} else {
			System.out.println("최대 속도(100km/h)에 도달했습니다");
		}
		
	}
	public void speedDown() {
		if(this.speed > 0) {
			this.speed = this.speed - 10;
		} else {
			System.out.println("이미 정지상태 입니다");
		}
	}
	public void carGear() {
		this.gear = this.speed / 10;
		System.out.println("현재 속도: "+speed+"km/h, 현재 기어: "+gear+"단");
		
	}
	public static void main(String[] args) {
		Gear gear = new Gear();
		gear.speedUp();
		gear.carGear();
		gear.speedUp();
		gear.speedUp();
		gear.speedUp();
		gear.carGear();
		gear.speedDown();
		gear.carGear();
		
		
		
	}

}
