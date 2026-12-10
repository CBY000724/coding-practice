package com.the.ex;

public class School {
	public static final String 	STUDENTS = "MAX_STUDENTS";
	public static final int 	MAX_STUDENTS = 30;
	public static final String	NAME = "SCHOOL_NAME";
	public static final String  SCHOOL_NAME = "우리학교";

	public static void main(String[] args) {
		System.out.print(School.STUDENTS);
		System.out.print("=");
		System.out.println(School.MAX_STUDENTS);
		System.out.print(School.NAME);
		System.out.print("=");
		System.out.println(School.SCHOOL_NAME);
	}

}