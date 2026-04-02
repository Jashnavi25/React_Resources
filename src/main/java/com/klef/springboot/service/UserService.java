package com.klef.springboot.service;

import java.util.List;

import com.klef.springboot.entity.User;

public interface UserService
{
	public String addUser(User user);
	public String updateUser(User user);
	public String deleteUser(int uid);
	public List<User> displayUsers();
	public User displayUserById(int uid);
	public long displayusercount();
}
