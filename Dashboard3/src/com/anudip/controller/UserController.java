package com.anudip.controller;

import java.util.List;

import com.anudip.dto.UserDTO;
import com.anudip.service.UserService;
import com.anudip.service.impl.UserServiceImpl;

public class UserController {

	UserService userService = new UserServiceImpl();

	public boolean saveUserRecord(UserDTO user) {

		boolean isUserSaved = userService.saveUser(user);

		return isUserSaved;

	}

	public boolean deleteUserRecord(String email1) {
		
		boolean isUserDelete = userService.deleteUser(email1);
		return isUserDelete;
	}
	
	public boolean updateUserRecord(UserDTO user) {

		boolean isUserUpdate = userService.updateUser(user);

		return isUserUpdate;

	}

	public UserDTO showUserRecord(String email3) {
		
		return userService.searchUser(email3);
	}
	
	public List<UserDTO> showAllUsers(){
		return userService.showAllUser();
	}

}
