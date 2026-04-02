package com.klef.springboot.controller;

import java.net.http.HttpResponse.BodyHandler;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.klef.springboot.entity.User;
import com.klef.springboot.service.UserService;

@RestController
@RequestMapping("userapi") // by default GET method
@CrossOrigin("*")   // * means any url
public class UserController 
{
	@Autowired
	private UserService service;
	
	@GetMapping("/")
	public String home()
	{
		return "Spring Boot Rest API - JPA Demo";
	}
	
	@PostMapping("/add")
	public ResponseEntity<String> addUser(@RequestBody User u)
	{
		String output = service.addUser(u);
		return ResponseEntity.status(201).body(output); // 201 - created
	}
	
	@PutMapping("/update")
	public ResponseEntity<String> updateUser(@RequestBody User u)
	{
		String output = service.updateUser(u);
		return ResponseEntity.status(200).body(output); // 200 - success
	}
	
	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteUser(@RequestParam int id)
	{
		String output = service.deleteUser(id);
		return ResponseEntity.status(200).body(output);
	}
	
	@GetMapping("/displayall")
	public ResponseEntity<List<User>> displayusers()
	{
		List<User> userlist = service.displayUsers();
		return ResponseEntity.ok().body(userlist);
	}
	
	@GetMapping("/display/{id}")
	public ResponseEntity<?> displayUserbyId(@PathVariable int id)
	{
		User u = service.displayUserById(id);
		
		if(u != null)
		{
			// return ResponseEntity.ok().body(u.toString()); // object will be displayed in string format
			return ResponseEntity.ok().body(u);
		}
		else
		{
			return ResponseEntity.ok().body("User ID Not Found"); // string type
		}
	}
	
	
	@GetMapping("/usercount")
	public ResponseEntity<String> displayusercount()
	{
		long count = service.displayusercount();
		return ResponseEntity.status(200).body("Total Users ="+count);
	}
	
}
