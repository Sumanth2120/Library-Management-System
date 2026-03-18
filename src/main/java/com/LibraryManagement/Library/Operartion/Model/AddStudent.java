package com.LibraryManagement.Library.Operartion.Model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="student_info")
public class AddStudent {
	@Id
	private int sid;
	private String sname;
	private String branch;
	private String qualification;
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String getQualification() {
		return qualification;
	}
	public void setQualification(String qualification) {
		this.qualification = qualification;
	}
	public AddStudent(int sid, String sname, String branch, String qualification) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.branch = branch;
		this.qualification = qualification;
	}
	public AddStudent() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
