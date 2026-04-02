package com.klef.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.springboot.entity.User;
import com.klef.springboot.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService 
{

	@Autowired
	private UserRepository repository;
	
	@Override
	public String addUser(User user) 
	{
		repository.save(user);
		return "User Added Successfully";
	}

	@Override
	public String updateUser(User user) 
	{
		Optional<User> optionaluser = repository.findById(user.getId());
		
		if(optionaluser.isPresent())
		{
			User u = optionaluser.get();
			
			u.setName(user.getName());
			u.setLocation(user.getLocation());
			u.setContact(user.getContact());
			
			repository.save(u);
			
			return "User Updated Successfully";			
		}
		else
		{
			return "User Id Not Found to Update";
		}
	}

	@Override
	public String deleteUser(int uid) 
	{
		Optional<User> optionaluser = repository.findById(uid);
		
		if(optionaluser.isPresent())
		{
			User u = optionaluser.get();
			repository.delete(u);
			
			return "User Deleted Successfully";
		}
		else
		{
			return "User Id Not Found to Delete";
		}
	}

	@Override
	public List<User> displayUsers()
	{
		return repository.findAll();
	}

	@Override
	public User displayUserById(int uid) 
	{
		return repository.findById(uid).orElse(null);
	}

	@Override
	public long displayusercount() 
	{
		return repository.count();
	}
	
	//save(), findById(), findAll(), delete(), deleteById()
	
}
