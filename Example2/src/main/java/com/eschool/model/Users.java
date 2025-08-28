package com.eschool.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Users {
	String name;
	@Id
	 @Column(unique = true)
	String email;
	String password;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Users(String name, String email, String password) {
		
		this.name = name;
		this.email = email;
		this.password = password;
	}
	public Users() {
	
		// TODO Auto-generated constructor stub
	}
	

}
