package com.mohit.jwtsecurity.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.mohit.jwtsecurity.models.User;
@Service
public class UserService {
	List<User> list = new ArrayList<>();

	public UserService() {
		//super();
		//this.list = list;
		list.add(new User("abc","abc", "abc@gmail.com"));
		list.add(new User("xyz","abcxyz", "xyz@gmail.com"));
		
	}
	// get all users
	 public List<User> getAllusers() {
		return this.list;
		 
	 }
	 // get single user
	 public User getUser(String username) {
		return this.list.stream().filter((user)-> user.getUsername().equals(username)).findAny().orElse(null);
		
		
		 
	 }
	 //add new user
	 public User addUser(User user) {
		 this.list.add(user);
		return user;
		 
	 }
	
	
	

}
