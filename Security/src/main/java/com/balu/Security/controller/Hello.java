package com.balu.Security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.balu.Security.model.User;
import com.balu.Security.service.userRegister;

@RestController
public class Hello {
	
	@Autowired
	private userRegister service;
	
	
	@GetMapping("/hello")
	public String greet() {
		return "hello security";
	}
	
	@PostMapping("/register")
	public User register(@RequestBody User user) {
		return service.saveUSer(user);
	}

}
