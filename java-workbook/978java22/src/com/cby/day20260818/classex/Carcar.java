package com.cby.day20260818.classex;

public class Carcar {
	public int speed = 0;
	public String name = "";
	
	public Carcar(String name) {
		this.name = name;
	}
	public void speedUp() {
		this.speed = this.speed + 10;
	}
	public void speedDown() {
		this.speed = this.speed - 10;
	}
	public void statement() {
		System.out.println("현재 차종: "+name+"속력은 "+speed+"입니다");
	}
	public static void main(String[] args) {
		Carcar c1 = new Carcar("소나타");
		c1.statement();
		c1.speedUp();
		c1.speedDown();
		c1.statement();
		c1.speedDown();
		c1.statement();

	}

}
