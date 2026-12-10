package com.cby.day20260818.classex;

import java.util.Objects;

public class Rectangle1 {
	private int width = 0;
	private int height = 0;
	
	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(height), Integer.valueOf(width));
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Rectangle1 other = (Rectangle1) obj;
		return height == other.height && width == other.width;
	}
	public int getWidth() {
		return width;
	}
	public void setWidth(int width) {
		this.width = width;
	}
	public int getHeight() {
		return height;
	}
	public void setHeight(int height) {
		this.height = height;
	}
	public Rectangle1(int width, int height) {
		super();
		this.width = width;
		this.height = height;
	}
	@Override
	public String toString() {
		return "Rectangle1 [width=" + width + ", height=" + height + "]";
	}
	
}
