package com.cby.day20260820.classex;

import java.util.Objects;

public class Car {
	private String carNumber = "";
	private int entryTime = 0;
	private boolean isParked;
	public Car(String carNumber, int entryTime, boolean isParked) {
		super();
		this.carNumber = carNumber;
		this.entryTime = entryTime;
		this.isParked = isParked;
	}
	@Override
	public int hashCode() {
		return Objects.hash(carNumber, Integer.valueOf(entryTime), Boolean.valueOf(isParked));
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Car other = (Car) obj;
		return Objects.equals(carNumber, other.carNumber) && entryTime == other.entryTime && isParked == other.isParked;
	}
	public String getCarNumber() {
		return carNumber;
	}
	public void setCarNumber(String carNumber) {
		this.carNumber = carNumber;
	}
	public int getEntryTime() {
		return entryTime;
	}
	public void setEntryTime(int entryTime) {
		this.entryTime = entryTime;
	}
	public boolean isParked() {
		return isParked;
	}
	public void setParked(boolean isParked) {
		this.isParked = isParked;
	}
	@Override
	public String toString() {
		return "[차량 번호: " + carNumber + ", 입차 시간: " + entryTime +"시"+ ", 주차여부: " + isParked + "]";
	}
	
}
