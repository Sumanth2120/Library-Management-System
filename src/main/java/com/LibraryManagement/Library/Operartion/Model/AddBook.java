package com.LibraryManagement.Library.Operartion.Model;

public class AddBook {
	private int bid;
	private String bname;
	private String bauthor;
	private String category;
	public int getBid() {
		return bid;
	}
	public void setBid(int bid) {
		this.bid = bid;
	}
	public String getBname() {
		return bname;
	}
	public void setBname(String bname) {
		this.bname = bname;
	}
	public String getBauthor() {
		return bauthor;
	}
	public void setBauthor(String bauthor) {
		this.bauthor = bauthor;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public AddBook(int bid, String bname, String bauthor, String category) {
		super();
		this.bid = bid;
		this.bname = bname;
		this.bauthor = bauthor;
		this.category = category;
	}
	public AddBook() {
		super();
		// TODO Auto-generated constructor stub
	}
		
}



