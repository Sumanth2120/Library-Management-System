package com.LibraryManagement.Library.Operartion.Model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="rack_info")
public class Rackinfo {
	@Id
	private int rackID;	
	private String category;
	public int getRackID() {
		return rackID;
	}
	public void setRackID(int rackID) {
		this.rackID = rackID;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public Rackinfo(int rackID, String category) {
		super();
		this.rackID = rackID;
		this.category = category;
	}
	public Rackinfo() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
