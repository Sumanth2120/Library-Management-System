package com.LibraryManagement.Library.Operartion.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.LibraryManagement.Library.Operartion.JRepository.libRepository;
import com.LibraryManagement.Library.Operartion.Model.AddBook;
import com.LibraryManagement.Library.Operartion.hRepository.HRepository;

@Service
public class LibServices {
	
	@Autowired
	libRepository repository;
	@Autowired
	HRepository hrepository;
	public String addBookService(AddBook book) {
		String msg = "";
		System.out.println(book.getCategory());
		int rackId = hrepository.getRackID(book.getCategory());
		System.out.println("After hibernate");
		if(rackId!=0) {
			int res = repository.addBookRepository(book, rackId);
			if(res==-1) {
				msg = "Book already exists";
			}else if(res==1) {
				msg = "Book inserted successfully";
			}
		}else {
			msg = "Invalid category";
		}
		return msg;
		
	}
	
	public String bookAvailabilityService(int bid) {
		String msg = "";
		int res = repository.bookAvailabilityRepository(bid);
		if(res==0) {
			msg = "Book is available";
		}else {
			msg = "Book is not available";
		}
		return msg;
	}
	
	public void issueBookService(int sid,int bid) {
		//check if the student is current student
		boolean studentEligibilityFlag = repository.checkStudentEligibility(sid);
		boolean bookAvailabilityFlag = repository.bookAvailabilityRepository(bid)==0?true:false;
		
		if(studentEligibilityFlag && bookAvailabilityFlag) {
			//to issue th book
			int noOfBookIssued = repository.noOfBookIssued(sid);   //3
			int noOfBookCanBeIssued = repository.noOfBooksCanBeIssued(sid);  //3
			if(noOfBookIssued<noOfBookCanBeIssued) {
				System.out.println("can issue the book");
				repository.issueBookRepository(sid, bid);
			}
			else {
				System.out.println("Exceeded the limit");
			}
		}else {											
			System.out.println("can't issue the book");
		}
		
		
	}
	public  int returnBookService(int sid,int bid) {
		boolean returnBookflag=repository.BookValidation(sid,bid);
		int fine=0;
		if(returnBookflag){
			int noOfDaysCanKeep=repository.noOfDaysStudentCanKeepBook(sid);
			int noOfDaysKeptBook=repository.noOfDaysStudentKeptBook(bid);
			repository.returnBookRepository(bid);
			if(noOfDaysKeptBook>noOfDaysCanKeep) {
				fine=(noOfDaysKeptBook-noOfDaysCanKeep)*1;
			}
		}else {
			System.out.println("the book is not issued to this student");
		}
		return fine;
	}
	public void renewalBookService(int sid,int bid) {
		boolean validateBookflag=repository.BookValidation(sid,bid);
		if(validateBookflag){
			int noOfDaysCanKeep=repository.noOfDaysStudentCanKeepBook(sid);
			int noOfDaysKeptBook=repository.noOfDaysStudentKeptBook(bid);
			if(noOfDaysKeptBook>noOfDaysCanKeep) {
				int renewals=repository.getRenewalsBookRepository(bid);
				if(renewals<2) {
					renewals++;
					repository.renewalsBookRepository(bid,renewals);
					System.out.println("book is renewaled");
				}else {
					int fine=returnBookService(sid,bid);
					System.out.println("fine: "+fine+"imposed and return the book ");
				}
			}else {
				int fine=returnBookService(sid,bid);
				System.out.println("fine: "+fine+"imposed and return the book ");
			}	
		}else {
			System.out.println("the book is not issued to this student");
			
		}
		
	}
}
