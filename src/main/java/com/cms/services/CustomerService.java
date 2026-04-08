package com.cms.services;

import com.cms.entity.Customer;

public interface CustomerService {

	   public boolean validate(Customer cus);
	   
	   public String addUser(Customer cus);
}
