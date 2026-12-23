package com.logitrack.service;

import org.springframework.stereotype.Service;

import com.logitrack.entity.User;
import com.logitrack.repository.UserRepository;
import java.util.*;

@Service
public class UserService {
	private final UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	public User saveUser(User user) {
		return userRepository.save(user);	   
	}
	
	public List<User> getAllUsers() {
		List<User> users = userRepository.findAll();
		return users;
	}
	
	
}
