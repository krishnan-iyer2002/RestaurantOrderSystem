package com.anudip.service;

import java.util.List;

import com.anudip.dto.UserDTO;

public interface UserService {
	
	boolean saveUser(UserDTO user);
	boolean updateUser(UserDTO user);
	boolean deleteUser(UserDTO user1);
	UserDTO searchUser(String email);
	List<UserDTO> showAllUser();
	boolean deleteUser(String email1);	

}
