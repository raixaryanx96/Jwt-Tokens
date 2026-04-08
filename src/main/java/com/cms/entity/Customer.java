package com.cms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Customer {
	  

	  @Id
	 private Long id;
	  @Column
	 private String username;
	  @Column
	 private String password;

	  
	  public Customer() {
		super();
		// TODO Auto-generated constructor stub
	  }


	
	  public Customer(Long id, String username, String password) {
		super();
		this.id = id;
		this.username = username;
		this.password = password;
	  }



	  public Long getId() {
		  return id;
	  }



	  public void setId(Long id) {
		  this.id = id;
	  }



	  public String getUsername() {
		  return username;
	  }



	  public void setUsername(String username) {
		  this.username = username;
	  }



	  public String getPassword() {
		  return password;
	  }



	  public void setPassword(String password) {
		  this.password = password;
	  }
	  
	  
	  
	  @Override
	   public String toString() {
		return "Customer [id=" + id + ", username=" + username + ", password=" + password + "]";
	}
	  

}
