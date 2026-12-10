package com.cby.day20260820.classex;

import java.util.Objects;

public class Books {
	private String title = "";
	private String author = "";
	private boolean isBorrowed;
	public Books(String title, String author, boolean isBorrowed) {
		super();
		this.title = title;
		this.author = author;
		this.isBorrowed = isBorrowed;
	}
	@Override
	public int hashCode() {
		return Objects.hash(author, Boolean.valueOf(isBorrowed), title);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Books other = (Books) obj;
		return Objects.equals(author, other.author) && isBorrowed == other.isBorrowed
				&& Objects.equals(title, other.title);
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public boolean isBorrowed() {
		return isBorrowed;
	}
	public void setBorrowed(boolean isBorrowed) {
		this.isBorrowed = isBorrowed;
	}
	@Override
	public String toString() {
		return "Books [title=" + title + ", author=" + author + ", isBorrowed=" + isBorrowed + "]";
	}

	
}
