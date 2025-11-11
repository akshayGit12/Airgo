package com.airgo.controller;

import java.net.HttpURLConnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.airgo.entity.User;
import com.airgo.model.ResponseMessage;
import com.airgo.model.UserRequest;
import com.airgo.service.UserService;
import com.airgo.utility.Constants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "Users", description = "User registration APIs")
public class UserController {

	@Autowired
	UserService userService;

	@Operation(summary = "Create User Register", description = "User Registration")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "user register successfully"),
			@ApiResponse(responseCode = "400", description = "user registration failure"),
			@ApiResponse(responseCode = "500", description = "Internal server error") })
	@PostMapping(value = "/register", consumes = "application/json", produces = "application/json")
	public ResponseEntity<ResponseMessage> registerUser(@Valid @RequestBody UserRequest userRequest) {
		try {
			User registerUser = userService.registerUser(userRequest);
			if (registerUser != null) {
				return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(
						HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "user register successfully", registerUser));
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(
					HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "User Register Failed", null));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(
					HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
	}
}
