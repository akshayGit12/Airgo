package com.airgo.serviceImpl;

import java.util.Base64;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.airgo.entity.User;
import com.airgo.model.UserRequest;
import com.airgo.repository.UserRepository;
import com.airgo.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository userRepository;

	@Override
	public User registerUser(UserRequest userRequest) {

		User user = new User();
		try {
			user.setFirstName(userRequest.getFirstName());
			user.setLastName(userRequest.getLastName());
			user.setEmail(userRequest.getEmail());
			user.setPassword(Base64.getEncoder().encodeToString(userRequest.getPassword().getBytes()));
			user.setBirthDate(userRequest.getBirthDate());
			user.setMobileNumber(userRequest.getMobileNumber());
			userRepository.save(user);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return user;
	}

}
