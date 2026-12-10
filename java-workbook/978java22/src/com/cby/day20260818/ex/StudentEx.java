package com.cby.day20260818.ex;

import com.cby.day20260818.classex.Students;

public class StudentEx {

	public static void main(String[] args) {
		System.out.println("시작");
		Students st1 = new Students();
		Students st2 = new Students();
		Students st3 = new Students("001","홍길순",20);
		st1.studentInfo();
		st2.studentInfo();
		st3.studentInfo();
		//System.out.println(st3.name+st3.id+st3.age);
		Students.setTotalCount(20);
		System.out.println(Students.getTotalCount());
		System.out.println("종료");
		
		
	}

}
