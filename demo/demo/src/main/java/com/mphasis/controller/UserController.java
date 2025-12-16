package com.mphasis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mphasis.entity.User;
import com.mphasis.service.UserServiceInterface;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("api/v1/users")
@Tag(name = "User API", description = "Operations related to User Management")
public class UserController {

	@Autowired
	private UserServiceInterface userService;

	@Operation(summary = "Get all users", description = "Fetches all users from the database")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Users retrieved successfully"),
			@ApiResponse(responseCode = "500", description = "Internal server error") })
	@GetMapping
	public List<User> getAllUsers() {
		return userService.findAll();
	}

	@Operation(summary = "Create a new user", description = "Adds a new user into the system")
	@ApiResponses(value = { @ApiResponse(responseCode = "201", description = "User created successfully"),
			@ApiResponse(responseCode = "400", description = "Invalid input data"),
			@ApiResponse(responseCode = "500", description = "Internal server error") })
	@PostMapping
	public User createUser(@RequestBody User user) {
		return userService.save(user);
	}
}
