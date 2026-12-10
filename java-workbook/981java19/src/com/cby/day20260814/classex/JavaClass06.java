//package com.cby.day20260814.classex;
//
//class Cat{
//	public String name;
//	public int age;
//	public Cat(String name, int age) {
//		this.name = name;
//		this.age = age;
//	}
//}
//
//class Function4{
//	public static Cat f1() {
//		Cat c1 = new Cat("나비",5);
//		return c1;
//	}
//	public static Cat[] f2(Cat[] arr) {
//		//10살이상인 고양이 나이 + 2
//		for(int i = 0;i<arr.length;i++) {
//			if(arr[i].age > 10) {
//				arr[i].age = arr[i].age+2;
//			}
//		}
//		
//		return arr;
//	}
//}
//public class JavaClass06 {
//
//	public static void main(String[] args) {
//		Cat c1 = Function4.f1();
//		System.out.println(c1.name+c1.age);
//		
//		Cat arr[] = new Cat[5];
//		arr[0] = new Cat("나비1",15);
//		arr[1] = new Cat("나비2",4);
//		arr[2] = new Cat("나비3",7);
//		arr[3] = new Cat("나비4",16);
//		arr[4] = new Cat("나비5",2);
//		
//		for(Cat c:arr) {
//			System.out.print(c.name+":"+c.age+"    ");
//		}
//		System.out.println();
//		
//		Cat arr1[] = Function4.f2(arr);
//		for(int i = 0;i<arr.length;i++) {
//			System.out.print(arr1[i].name+":"+arr1[i].age+"    ");
//		}
//	}
//
//}
