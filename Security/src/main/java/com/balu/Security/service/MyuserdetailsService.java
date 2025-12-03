package com.balu.Security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.balu.Security.model.User;
import com.balu.Security.model.userPrincipal;
import com.balu.Security.repo.userrepo;

@Service
public class MyuserdetailsService  implements UserDetailsService{
	@Autowired
    private userrepo repo;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		User user = repo.findByUsername(username);
		if(user == null) {
			System.out.println("Not found");
			throw new UsernameNotFoundException("user not found");
		}
		return new userPrincipal(user);
	}

}
