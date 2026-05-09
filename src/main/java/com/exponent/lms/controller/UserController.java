package com.exponent.lms.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exponent.lms.dto.UserDto;
import com.exponent.lms.entity.User;
import com.exponent.lms.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired
	private UserService userService;
	private static final Logger log = LogManager.getLogger(UserController.class);

	@PostMapping("/register")
	public ResponseEntity<UserDto> registerUser(@RequestBody User user) {
	    log.info("User register start");
		ResponseEntity<UserDto>response =userService.registerUser(user);
	    return response;	
	}
	@GetMapping("/users")
	public ResponseEntity<UserDto> getAllusers() {
	    return userService.getAllUsers();
	}
	
	@GetMapping("/getuserByid/{id}")
	public ResponseEntity<UserDto> getUserById(@PathVariable("id")int id){
		ResponseEntity<UserDto>response = userService.getUserById(id);
		return response;
	}
	@PatchMapping("/updateUser/{id}")
	public ResponseEntity<UserDto> updateUserById(@PathVariable int id,
	        @RequestBody User user) {
	    return userService.updateUserById(id, user);
	}
	@DeleteMapping("/deleteUser/{id}")
	public ResponseEntity<UserDto> deleteUser(@PathVariable("id") int id,@RequestBody User user){
		ResponseEntity<UserDto> response=userService.deleteUser(id,user);
		return response;
		
	}
	
}
