package com.cby.day20260819.ex;

import java.util.Objects;

public class Rect {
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
		Rect other = (Rect) obj;
		return height == other.height && width == other.width;
	}
	public Rect() {
		super();
	}
	public Rect(int width) {
		this(width,width);
	}
	public Rect(int width, int height) {
		super();
		this.width = width;
		this.height = height;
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

	@Override
	public String toString() {
		return "Rect [width=" + width + ", height=" + height + "]";
	}

	
}
