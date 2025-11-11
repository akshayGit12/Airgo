package com.airgo.service;

import com.airgo.entity.User;
import com.airgo.model.UserRequest;

public interface UserService {

	public User registerUser(UserRequest userRequest);
}
