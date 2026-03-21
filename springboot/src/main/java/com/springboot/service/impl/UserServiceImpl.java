package com.springboot.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.dto.UserDto;
import com.springboot.exception.DuplicateEntryException;
import com.springboot.mapper.UserMapper;
import com.springboot.model.User;
import com.springboot.repository.UserRepository;
import com.springboot.service.UserService;

@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepository userRepository;
	
	public UserDto register(UserDto userDto) {
		User user = UserMapper.mapToUser(userDto);
		
		User isExistingUser = userRepository.findByEmail(user.getEmail()).orElse(null);
		
		if(isExistingUser != null) {
			throw new DuplicateEntryException("User with this email already exists");
		}
		
		user.setPassword(userDto.getPassword());
		
		User savedUser = userRepository.save(user);
		
		return UserMapper.mapToUserDto(savedUser);
	}
}
