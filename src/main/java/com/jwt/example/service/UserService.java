package com.jwt.example.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.jwt.example.models.User;

@Service
public class UserService {

	private List<User> store=new ArrayList();
	
	public UserService() {
	   store.add(new User(UUID.randomUUID().toString(),"Akshay", "shindeakshay.dev@gmail.com"));
	   store.add(new User(UUID.randomUUID().toString(),"shubham", "shubham@gmail.com"));
	   store.add(new User(UUID.randomUUID().toString(),"Harsh", "Harsh@gmail.com"));
	   store.add(new User(UUID.randomUUID().toString(),"Ankit", "Ankit.dev@gmail.com"));

	}

	public List<User> getUsers() {
		return store;
	}
	
	
}
