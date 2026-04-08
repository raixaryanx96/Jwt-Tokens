package com.cms.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cms.entity.Customer;
import com.cms.repository.CustomerRepository;

@Service
public class CustomerServiceImplementation implements CustomerService  {
	
	
	CustomerRepository customerRepo;


	public CustomerServiceImplementation(CustomerRepository customerRepo) {
		super();
		this.customerRepo = customerRepo;
	}
	
	
	@Override
	public boolean validate(Customer cus) {
		
		   String dbPass = customerRepo.findById(cus.getId()).get().getPassword();
		   return cus.getPassword().equals(dbPass);
	}
	
	
	@Override
	public String addUser(Customer cus) {
		// check username exists or not
		
		String uName = cus.getUsername();
		
		Customer dbCus = customerRepo.findByUsername(uName);
		
		boolean exists = (dbCus != null);
		
		if(exists == true) {
			
			  return "username already exists";
		}
		
		// Here we add/register the user.
		
	      customerRepo.save(cus);
	      
	      return "user added successfully";
	}
	
	
	
	/*public boolean validate(Customer cus) {

	    Optional<Customer> optionalCustomer = customerRepo.findById(cus.getId());

	    if (optionalCustomer.isPresent()) {
	        Customer dbCustomer = optionalCustomer.get();
	        String dbPass = dbCustomer.getPassword();

	        return cus.getPassword().equals(dbPass);
	    }

	    return false;
	}*/
	
	

	
	       
}
