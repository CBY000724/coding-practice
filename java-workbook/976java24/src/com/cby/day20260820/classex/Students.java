package com.cby.day20260820.classex;

import java.util.Objects;

public class Students {
	private String name = "";
	private int korean = 0;
	private int english = 0;
	private int math = 0;
	private double average = (korean + english + math) / 3.0;
	public Students(String name, int korean, int english, int math, double average) {
		super();
		this.name = name;
		this.korean = korean;
		this.english = english;
		this.math = math;
		this.average = average;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getKorean() {
		return korean;
	}
	public void setKorean(int korean) {
		this.korean = korean;
	}
	public int getEnglish() {
		return english;
	}
	public void setEnglish(int english) {
		this.english = english;
	}
	public int getMath() {
		return math;
	}
	public void setMath(int math) {
		this.math = math;
	}
	public double getAverage() {
		return average;
	}
	public void setAverage(double average) {
		this.average = average;
	}
	@Override
	public int hashCode() {
		return Objects.hash(Double.valueOf(average), Integer.valueOf(english), Integer.valueOf(korean),
				Integer.valueOf(math), name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Students other = (Students) obj;
		return Double.doubleToLongBits(average) == Double.doubleToLongBits(other.average) && english == other.english
				&& korean == other.korean && math == other.math && Objects.equals(name, other.name);
	}
	@Override
	public String toString() {
		return "[이름 = " + name + ", 국어점수 = " + korean + "점"+ ", 영어점수 = " + english + "점"+ ", 수학점수 = " + math + "점"
				+ ", 평균 = " + String.format("%.2f", average) + "]";
	}
	
	
}
