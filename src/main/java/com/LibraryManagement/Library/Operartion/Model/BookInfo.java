package com.LibraryManagement.Library.Operartion.Model;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="Book_info")
public class BookInfo {
	@Id
	private int bid;
	private String bname;
	private String bauthor;
	private String category;
	private int rackId;
	private int sid;
	@Column(name="issue_date")
	private Date isuueDate;
	private int renewals;
	public int getBid() {
		return bid;
	}
	public void setBid(int bid) {
		this.bid = bid;
	}
	public String getBanme() {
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
	public int getRackId() {
		return rackId;
	}
	public void setRackId(int rackId) {
		this.rackId = rackId;
	}
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public Date getIsuueDate() {
		return isuueDate;
	}
	public void setIsuueDate(Date isuueDate) {
		this.isuueDate = isuueDate;
	}
	public int getRenewals() {
		return renewals;
	}
	public void setRenewals(int renewals) {
		this.renewals = renewals;
	}
	public BookInfo(int bid, String bname, String bauthor, String category, int rackId, int sid, Date isuueDate,
			int renewals) {
		super();
		this.bid = bid;
		this.bname = bname;
		this.bauthor = bauthor;
		this.category = category;
		this.rackId = rackId;
		this.sid = sid;
		this.isuueDate = isuueDate;
		this.renewals = renewals;
	}
	public BookInfo() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
