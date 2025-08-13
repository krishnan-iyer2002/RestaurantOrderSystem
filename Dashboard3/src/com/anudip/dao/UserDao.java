package com.anudip.dao;


import java.util.List;
import com.anudip.dto.UserDTO;
public interface UserDao {
	
	boolean saveUser(UserDTO user);
	boolean updateUser(UserDTO user);
	boolean deleteUser(String email);
	UserDTO searchUser(String email);
	List<UserDTO> showAllUser();

}
