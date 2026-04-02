package com.klef.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.springboot.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>
{
	
}
