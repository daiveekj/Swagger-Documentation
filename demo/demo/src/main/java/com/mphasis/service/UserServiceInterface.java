package com.mphasis.service;

import java.util.List;

import com.mphasis.entity.User;

 
public interface UserServiceInterface {
    List<User> findAll();
    User save(User user);
}
