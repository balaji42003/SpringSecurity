package com.balu.Security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.balu.Security.model.User;
import com.balu.Security.repo.userrepo;

@Service

public class userRegister {
	@Autowired
	private userrepo repo;
	
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

	public User saveUSer(User user) {
		// TODO Auto-generated method stub
		user.setPassword(encoder.encode(user.getPassword()));
		return repo.save(user);
	}

}
