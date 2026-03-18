package com.LibraryManagement.Library.Operartion.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
	@RequestMapping(method = RequestMethod.POST,path = "/method")
	public void method() {
		System.out.println("inside the first controller method");
	}

	@GetMapping("/getMethod")
	public void method1() {
		System.out.println("get method 1");
	}
}
