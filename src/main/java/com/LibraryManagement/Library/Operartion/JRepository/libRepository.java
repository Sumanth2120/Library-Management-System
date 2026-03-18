package com.LibraryManagement.Library.Operartion.JRepository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLIntegrityConstraintViolationException;

import org.springframework.stereotype.Repository;

import com.LibraryManagement.Library.Operartion.Model.AddBook;


	@Repository
public class libRepository{
	public int getRackID(String category) {
		int rackID=0;
		System.out.println("inside get rackid");
		try {		Connection con=RepositoryUtility.getConnection();
			System.out.println("con");
			String query = "select rackID from rack_info where category = '"+category+"'";
			PreparedStatement st = con.prepareStatement(query);
			
			
			System.out.println(category);
			
			ResultSet rs = st.executeQuery(query);
			
			while(rs.next()) {
				rackID = rs.getInt(1);
			}
			System.out.println(rackID);
			
			con.close();
			
		}catch(Exception e) {
			e.getStackTrace();
		}
		
		return rackID;
		
	}
	
	public int addBookRepository(AddBook book,int rackId) {
		int res = 0;
		try {
			Connection con = RepositoryUtility.getConnection();
			
			String query = "insert into Book_info(bid,bname,bauthor,category,rackId) values(?,?,?,?,?)";
			PreparedStatement pst = con.prepareStatement(query);
			
			pst.setInt(1,book.getBid());
			pst.setString(2,book.getBname());
			pst.setString(3,book.getBauthor());
			pst.setString(4,book.getCategory());
			pst.setInt(5,rackId);
			
			
			res = pst.executeUpdate();
			
			con.close();
		}catch(SQLIntegrityConstraintViolationException e) {
			res = -1;
		}catch(Exception e) {
			System.out.println(e.getMessage());
			res = -2;
		}
		return res;
	}
	
	
	public int bookAvailabilityRepository(int bid) {
		int res = 0;
		try {
			Connection con = RepositoryUtility.getConnection();
			
			String query = "select sid from Book_info where bid = ?";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setInt(1, bid);
			
			ResultSet rs = pst.executeQuery();
			
			while(rs.next()) {
				res = rs.getInt(1);
			}
			con.close();
			
		}catch(Exception e) {
			res = -1;
		}
		return res;
	}
	
	public boolean checkStudentEligibility(int sid) {
		boolean res = false;
		try {
			Connection con = RepositoryUtility.getConnection();
			
			String query = "select * from student_info where sid = ?";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setInt(1, sid);
			
			ResultSet rs = pst.executeQuery();
			
			while(rs.next()) {
				res = true;
			}
			con.close();
			
		}catch(Exception e) {
			
		}
		return res;
	}
	
	public int noOfBookIssued(int sid) {
		int res = 0;
		try {
			Connection con = RepositoryUtility.getConnection();
			
			String query = "select count(bid) from Book_info where sid = ?";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setInt(1, sid);
			
			ResultSet rs = pst.executeQuery();
			
			while(rs.next()) {
				res = rs.getInt(1);
			}
			con.close();
			
		}catch(Exception e) {
			
		}
		return res;
	}
	
	public int noOfBooksCanBeIssued(int sid) {
		int res = 0;
		try {
			Connection con = RepositoryUtility.getConnection();
			
			String query = "select noOfBooks from student_info si inner join student_criteria sc on si.qualification=sc.qualification where si.sid = ?";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setInt(1, sid);
			
			ResultSet rs = pst.executeQuery();
			
			while(rs.next()) {
				res = rs.getInt(1);
			}
			con.close();
			
		}catch(Exception e) {
			
		}
		return res;
	}
	
	
	public int issueBookRepository(int sid,int bid) {
		int res = 0;
		try {
			Connection con = RepositoryUtility.getConnection();
			
			String query = "update Book_info set sid = ?,issue_date=sysdate(),renewals=0 where bid = ?";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setInt(1,sid);
			pst.setInt(2,bid);
			
			res = pst.executeUpdate();
			
			con.close();
			
		}catch(Exception e) {
			
		}
		return res;
	}
	public boolean BookValidation(int sid,int bid) {
		boolean validateBookflag=false;
		try {
			Connection con = RepositoryUtility.getConnection();
			String query="select * from Book_info where bid=? and sid=?";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setInt(1, bid);
			pst.setInt(2, sid);
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				validateBookflag=true;
			}
			con.close();
			
			
		}catch(Exception e){
			
		}
		return validateBookflag;
	}
	public int noOfDaysStudentCanKeepBook(int sid) {
		int res = 0;
		try {
			Connection con = RepositoryUtility.getConnection();
			
			String query = "select noOfDays from student_info si inner join student_criteria sc on si.qualification=sc.qualification where si.sid = ?";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setInt(1, sid);
			
			ResultSet rs = pst.executeQuery(); 
			
			while(rs.next()) {
				res = rs.getInt(1);
			}
			con.close();
			
		}catch(Exception e) {
			
		}
		return res;
	}
	public int noOfDaysStudentKeptBook(int bid) {
		int days=0;
		try {
			Connection con = RepositoryUtility.getConnection();
						
			String query="select DATEDIFF(sysdate(),issue_date) AS days from Book_info where bid=?";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setInt(1,bid);
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				days=rs.getInt(1);
			}
			con.close();
			
		}catch(Exception e) {
			
		}
		return days;
		
	}
	public void returnBookRepository(int bid) {
		try {
			Connection con=RepositoryUtility.getConnection();
			String query="update Book_info set sid=0 where bid=?";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setInt(1, bid);
			pst.executeUpdate();
			con.close();
		
		}catch(Exception e) {
			
		}
	}
	public int getRenewalsBookRepository(int bid) {
		int renewals=0;
		try {
			Connection con =RepositoryUtility.getConnection();
			String query="select renewals from Book_info where bid=?";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setInt(1,bid);
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				renewals=rs.getInt(renewals);
			}
			con.close();
			
			
		}catch(Exception e) {
			
		}
		return renewals;
	}
	public void renewalsBookRepository(int bid,int renewals) {
		try {
			Connection con =RepositoryUtility.getConnection();
			String query="update Book_info renewals=? and issue_date=sysdate() date where bid=?";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setInt(1,renewals);
			pst.setInt(2,bid);
			pst.executeUpdate();
			
			con.close();	
		}catch(Exception e) {
			
		}
		
	}
	

	
	
	
}

