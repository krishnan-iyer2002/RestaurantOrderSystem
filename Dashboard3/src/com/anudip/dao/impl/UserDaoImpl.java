package com.anudip.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.anudip.dao.UserDao;
import com.anudip.dto.UserDTO;
import com.anudip.utility.DbConnection;

public class UserDaoImpl implements UserDao{
	
	private Connection con = null;
	private PreparedStatement ps = null;
	private ResultSet rs = null;

	@Override
	public boolean saveUser(UserDTO user) {
		try {
			con = DbConnection.establishConnetion();
			ps = con.prepareStatement("insert into tbl_user(first_name,last_name,email,password) values(?,?,?,?)");
			ps.setString(1, user.getFirstName());
			ps.setString(2, user.getLastName());
			ps.setString(3, user.getEmail());
			ps.setString(4, user.getPassword());
			
			int rows = ps.executeUpdate();
			if(rows>0)
				return true;
			else
				return false;
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				if(rs!=null)
					rs.close();
				if(ps!=null)
					ps.close();
				if(con!=null)
					con.close();
			}				
			catch (Exception e2) {
				e2.printStackTrace();	
			}
			
			
		}
		return false;
	}

	@Override
	public boolean updateUser(UserDTO user) {
		try {
			con = DbConnection.establishConnetion();
			ps = con.prepareStatement("Update tbl_user set password=? where Email=? ");
			
			ps.setString(1, user.getPassword());
			ps.setString(2, user.getEmail());
			
			int rows = ps.executeUpdate();
			if(rows>0)
				return true;
			else
				return false;
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				if(rs!=null)
					rs.close();
				if(ps!=null)
					ps.close();
				if(con!=null)
					con.close();
			}				
			catch (Exception e2) {
				e2.printStackTrace();	
			}
			
			
		}
		return false;
	}

	@Override
	public boolean deleteUser(String email) {
		try {
			con = DbConnection.establishConnetion();
			ps = con.prepareStatement("delete from tbl_user where Email=?");
			
			ps.setString(1,email);
			
			
			int rows = ps.executeUpdate();
			if(rows>0)
				return true;
			else
				return false;
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				if(rs!=null)
					rs.close();
				if(ps!=null)
					ps.close();
				if(con!=null)
					con.close();
			}				
			catch (Exception e2) {
				e2.printStackTrace();	
			}
			
			
		}
		return false;
	}

	@Override
	public UserDTO searchUser(String email) {
		UserDTO user=null;
		try {
			con = DbConnection.establishConnetion();
			ps = con.prepareStatement("Select * from tbl_user where email=?");
			
			ps.setString(1,email);
			
			
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int id=rs.getInt("user_id");
				String fname=rs.getString("first_name");
				String lname=rs.getString("last_name");
				String email4=rs.getString("Email");
				String pass=rs.getString("Password");
				user=new UserDTO(id, fname, lname, email4, pass);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				if(rs!=null)
					rs.close();
				if(ps!=null)
					ps.close();
				if(con!=null)
					con.close();
			}				
			catch (Exception e2) {
				e2.printStackTrace();	
			}
			
			
		}
		return user;
	}

	@Override
	public List<UserDTO> showAllUser() {
		List<UserDTO> userList = new ArrayList<>();
		con = DbConnection.establishConnetion();
		
		try {
			String query = "Select id,first_name, last_name, email, password from tbl_user";
			ps = con.prepareStatement(query);
			rs = ps.executeQuery();
			
			while(rs.next()) {
				UserDTO user = new UserDTO(
						rs.getInt("Id"), 
						rs.getString("first_name"), 
						rs.getString("last_name"), 
						rs.getString("email"), 
						rs.getString("password")
						);
				userList.add(user);
			}
		}catch (SQLException e){
			e.printStackTrace();
		}
		
		return userList;
	}

}
