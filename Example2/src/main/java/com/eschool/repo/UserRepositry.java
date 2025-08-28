package com.eschool.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eschool.model.Users;

public interface UserRepositry extends JpaRepository<Users, String> {
	

}
