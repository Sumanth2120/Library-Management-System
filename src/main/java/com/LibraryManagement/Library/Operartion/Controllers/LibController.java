package com.LibraryManagement.Library.Operartion.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.LibraryManagement.Library.Operartion.Model.AddBook;
import com.LibraryManagement.Library.Operartion.Services.LibServices;



@RestController
public class LibController {
	
	@Autowired
	LibServices service;
	
	
	@PostMapping("/addBook")
	public void addBook(@RequestBody AddBook book) {
		System.out.println("inside addbook");
		
		//LibraryService service = new LibraryService();
		String msg = service.addBookService(book);
		System.out.println(msg);
	}
	
	@GetMapping("/bookAvailability/{bid}")
	public void bookAvailability(@PathVariable int bid) {
		System.out.println(bid);
		String msg = service.bookAvailabilityService(bid);
		System.out.println(msg);
	}
	
	@GetMapping("/issueBook")
	public void issueBook(@RequestParam int sid,@RequestParam int bid) {
		service.issueBookService(sid, bid);
	}
	@GetMapping("/returnBook")
	public void returnBook(@RequestParam int sid,@RequestParam int bid) {
		int fine=service.returnBookService(sid,bid);
		System.out.println(fine);
		
	}
	@GetMapping("/renewalBook")
	public void renewalBook(@RequestParam int sid,@RequestParam int bid) {
		service.renewalBookService(sid, bid);
	}
	
	
}


