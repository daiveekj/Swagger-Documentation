package com.mphasis.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mphasis.entity.User;
import com.mphasis.repository.UserRepository;

 
@Service
public class UserService implements UserServiceInterface {
 
	@Autowired
	private UserRepository userRepository;
 
	@Override
	public List<User> findAll() {
		return userRepository.findAll();
	}
 
	@Override
	public User save(User user) {
		return userRepository.save(user);
	}
}