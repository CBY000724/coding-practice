package com.cby.day20260814.classex;

public class Class24_13 {
	
	public static void main(String[] args) {
		System.out.println("-- main start --");
		function1();
		function3();
		function4();
		System.out.println("-- main end --");

	}
	public static void function1() {
		System.out.println("function1");
		function5();
		function6();
	}
	public static void function5() {
        System.out.println("function5");
        function3();
    }
    public static void function3() {
        System.out.println("function3");
    }
    public static void function4() {
        System.out.println("function4");
    }
    public static void function6() {
        System.out.println("function6");
    }

}
