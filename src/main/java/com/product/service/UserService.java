package com.product.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.product.model.User;
import com.product.repository.UserRepository;
@Service
public class UserService {
	@Autowired
	UserRepository repository;
	
	public User login(String username, String password) {
		return repository.getUserByUsernameAndPassword(username, password);
	}
	public boolean registerUser(User user) {
		return repository.save(user)!=null;
	}
}
