package com.anudip.service.impl;


import java.util.List;

import com.anudip.dao.UserDao;
import com.anudip.dao.impl.UserDaoImpl;
import com.anudip.dto.UserDTO;
import com.anudip.service.UserService;

public class UserServiceImpl implements UserService{
	
	UserDao userDao = new UserDaoImpl();

	@Override
	public boolean saveUser(UserDTO user) {
		
		return userDao.saveUser(user);
	}

	@Override
	public boolean updateUser(UserDTO user) {
		return userDao.updateUser(user);
	}

	@Override
	public boolean deleteUser(String email1) {
		return userDao.deleteUser(email1);
	}

	@Override
	public UserDTO searchUser(String email) {
		return userDao.searchUser(email);
	}

	@Override
	public List<UserDTO> showAllUser() {
		return userDao.showAllUser();
	}

	@Override
	public boolean deleteUser(UserDTO user1) {
		// TODO Auto-generated method stub
		return false;
	}

}
