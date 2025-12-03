package com.balu.Security.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.balu.Security.model.User;

@Repository

public interface userrepo extends JpaRepository<User, Integer> {

	User findByUsername(String username);

}
