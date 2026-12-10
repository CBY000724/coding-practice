package com.cby.day20260813.classex;
class Human {
	public int age;
	public String name;
	public Human() {
		this.age= 0;
		this.name = "Unknown";
	}
	public Human(String name) {
		this.name = name;
		this.age = 0;
	}
	public Human(int age, String name) {
		this.age = age;
		this.name = name;
	}
}

public class Class4 {

	public static void main(String[] args) {
//		Human h = new Human(25, "Alice");
//		System.out.println(h.name +"의 나이는 "+h.age+"살입니다.");
//		
//		Human h2 = new Human(30, "Bob");
//		System.out.println(h2.name +"의 나이는 "+h2.age+"살입니다.");
		
		Human h1 = new Human();
		System.out.println(h1.name+"의 나이는 "+h1.age+"살입니다.");
		
		Human h2 = new Human("Charlie");
		System.out.println(h2.name+"의 나이는 "+h2.age+"살입니다.");
		
		Human h3 = new Human(45, "David");
		System.out.println(h3.name+"의 나이는 "+h3.age+"살입니다.");

	}

}
