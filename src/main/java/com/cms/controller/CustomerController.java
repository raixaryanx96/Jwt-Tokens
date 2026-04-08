package com.cms.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cms.entity.Customer;
import com.cms.services.CustomerServiceImplementation;

@RestController
public class CustomerController {
	
	  CustomerServiceImplementation customerServImp;
	  

	public CustomerController(CustomerServiceImplementation customerServImp) {
		super();
		this.customerServImp = customerServImp;
	}
	
	   @GetMapping("/dis")
	  public String display() {
		  
		  return "working";
	  }

	   @PostMapping("/login")
	   public String login(@RequestBody Customer cus) {
		   
		      if(customerServImp.validate(cus)) {
		      
		       return "Loign Successfully";
	        }else {
		   
		       return "login fail";
	       }
		
	   }
		      
	   @PostMapping("/register")	      
	   public String register(@RequestBody Customer cus) {
		   
		     return customerServImp.addUser(cus);
		   
	   }


	   
}
