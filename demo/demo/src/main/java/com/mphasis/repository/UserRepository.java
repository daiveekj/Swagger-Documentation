package com.mphasis.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mphasis.entity.User;

 
public interface UserRepository extends JpaRepository<User, Integer> {
}
 