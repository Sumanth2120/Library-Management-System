package com.LibraryManagement.Library.Operartion.hRepository;


import java.util.List;



import org.hibernate.Session;

import org.hibernate.Transaction;

import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import com.LibraryManagement.Library.Operartion.Model.AddBook;
import com.LibraryManagement.Library.Operartion.Model.AddStudent;
import com.LibraryManagement.Library.Operartion.Model.BookInfo;
import com.LibraryManagement.Library.Operartion.Model.Rackinfo;

@Repository
public class HRepository {
	public int getRackID(String category){
		int rackID=0;
		try {
			Session ses=HibernateUtility.getSession();
			String q="select * from rack_info where category='"+category+"'";
			System.out.println(q);
			Query query=ses.createNativeQuery(q,Rackinfo.class);
			List<Rackinfo> rc=query.list();
			for(Rackinfo r:rc) {
				rackID=r.getRackID();
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return rackID;
	}
	public int addBookRepository(AddBook book,int rackId) {
		int res=0;
		try {
			
			Session ses=HibernateUtility.getSession();
			Transaction tx=ses.beginTransaction();
			BookInfo bi=new BookInfo();
			bi.setBid(book.getBid());
			bi.setBname(book.getBname());
			bi.setBauthor(book.getBauthor());
			bi.setCategory(book.getCategory());
			bi.setRackId(rackId);
			bi.setSid(0);
			bi.setIsuueDate(null);
			bi.setRenewals(0);
			ses.save(bi);
			tx.commit();
			ses.close();
			res=1;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return res;
	}
		
		

	public int bookAvailabilityRepository(int bid) {
		int res=0;
		try {
			Session ses=HibernateUtility.getSession();
			BookInfo bi=ses.get(BookInfo.class,bid);
			res=bi.getSid();
			ses.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return res;
			
	}
	public boolean checkStudentEligibility(int sid) {
		boolean res = false;
		try {
			Session ses=HibernateUtility.getSession();
			AddStudent st=ses.get(AddStudent.class, sid);
			if(st.getSname() != null) {
				res=true;
			}
		}catch(Exception e) {
			e.printStackTrace();			
		}
		return res;
				
	}
	public int noOfBookIssued(int sid) {
		int res=0;
		try {
			Session ses=HibernateUtility.getSession();
			String q="select * from Book_info where sid = ?";
			Query query=ses.createNativeQuery(q);
			List<BookInfo> bookList=query.list();
			res=bookList.size();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return res;
	
	}
	public int noOfBooksCanBeIssued(int sid) {
		//if it this method gets error then all methods below this method get errors
		int res=0;
		try {
			Session ses=HibernateUtility.getSession();
			String q="select noOfBooks from student_info si inner join student_criteria sc on si.qualification=sc.qualification where si.sid ="+sid;
			Query query=ses.createNativeQuery(q);
			List<Integer> Ilist=query.list();
			res=Ilist.get(0);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return res;
	}
	public int issueBookRepository(int sid,int bid) {
		Session ses=HibernateUtility.getSession();
		int res=0;
		try {
			Transaction tx=ses.beginTransaction();
			BookInfo bi=ses.get(BookInfo.class,bid);
			
			bi.setSid(sid);
			bi.setIsuueDate(new java.sql.Date(System.currentTimeMillis()));
			bi.setRenewals(0);
			ses.update(bi);
			tx.commit();
			res=1;
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			ses.close();
		}
		return res;
	}
	public boolean BookValidation(int sid,int bid) {
		boolean validateBookflag=false;
		Session ses=HibernateUtility.getSession();
		try {
			String q="select * from Book_info where bid=:bid and sid=:sid";
			Query query=ses.createNativeQuery(q);
			query.setParameter("bid",bid);
			query.setParameter("sid",sid);
			List<BookInfo> blist=query.list();
			if(blist.size()!=0) {
				validateBookflag=true;
			}	
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			ses.close();
		}
		return validateBookflag; 
	}
	public int noOfDaysStudentCanKeepBook(int sid) {
		Session ses=HibernateUtility.getSession();
		int noOfDaysCanKeep = 0;
		try {
			String q = "select noOfDays from student_info si inner join student_criteria sc on si.qualification=sc.qualification where si.sid =:sid";
			Query query=ses.createNativeQuery(q);
			query.setParameter("sid",sid);
			Object singleresult=query.getSingleResult();
			noOfDaysCanKeep =(int)singleresult;
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			ses.close();
		}
		return noOfDaysCanKeep;
		
	}
	public int noOfDaysStudentKeptBook(int bid) {
		int days=0;
		Session ses=HibernateUtility.getSession();
		try {
			
			String q="select DATEDIFF(sysdate(),issue_date) AS days from Book_info where bid="+bid;
			
			Query query=ses.createNativeQuery(q);
			
			Object singleResult = query.getSingleResult();
			days=(int)singleResult;
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			ses.close();
	
		}
		return days;
		
	}
	public void returnBookRepository(int bid) {
		try {
			Session ses=HibernateUtility.getSession();
			Transaction tx=ses.beginTransaction();
			BookInfo bi=ses.get(BookInfo.class,bid);
			bi.setSid(0);
			bi.setRenewals(0);
			ses.update(bi);
			tx.commit();
			ses.close();
		
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	public int getRenewalsBookRepository(int bid) {
		int renewals=0;
		try {
			Session ses=HibernateUtility.getSession();
			BookInfo bi=ses.get(BookInfo.class,bid);
			renewals=bi.getRenewals();
			ses.close();
						
		}catch(Exception e) {
			e.printStackTrace();
		}
		return renewals;
		
	}
	public void renewalsBookRepository(int bid,int renewals) {
		try {
			Session ses=HibernateUtility.getSession();
			Transaction tx=ses.beginTransaction();
			BookInfo bi=ses.get(BookInfo.class, bid);
			bi.setRenewals(renewals);
			ses.update(bi);
			tx.commit();
			ses.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}
}
