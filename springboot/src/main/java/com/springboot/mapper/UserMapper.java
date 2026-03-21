package com.springboot.mapper;

import com.springboot.dto.UserDto;
import com.springboot.model.User;

public class UserMapper {
	public static UserDto mapToUserDto(User user) {
		UserDto userDto = new UserDto();
		userDto.setName(user.getName());
		userDto.setEmail(user.getEmail());
		
		return userDto;
	}
	
	public static User mapToUser(UserDto userDto) {
		User user = new User();
		user.setName(userDto.getName());
		user.setEmail(userDto.getEmail());
		user.setPassword(userDto.getPassword());
		
		return user;
	}
}
