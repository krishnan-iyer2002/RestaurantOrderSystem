package com.anudip.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.anudip.dao.CartDao;
import com.anudip.dto.CartDTO;
import com.anudip.utility.DbConnection;

public class CartDaoImpl implements CartDao {
	Connection con = null;
	ResultSet rs = null;
	PreparedStatement ps = null;
	@Override
	public boolean addToCart(CartDTO cart) {
		try {
			con = DbConnection.establishConnetion();
			ps = con.prepareStatement("Insert into tbl_cart (food_id, user_id, quantity) values (?,?,?)");
			ps.setInt(1, cart.getFood_id());
			ps.setInt(2, cart.getUser_id());
			ps.setInt(3, cart.getQuantity());
			
			int rows = ps.executeUpdate();
			if(rows > 0) {
				return true;
			}else {
				return false;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				if(ps!=null)
					ps.close();
				if(rs!=null)
					rs.close();
				if(con!=null)
					con.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return false;
	}

	@Override
	public boolean deleteFromCart(int id) {
		try {
			con = DbConnection.establishConnetion();
			ps = con.prepareStatement("delete from tbl_cart where cart_id = ?");
			ps.setInt(1, id);
			
			int rows = ps.executeUpdate();
			if(rows>0) {
				return true;
			}else {
				return false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				if(ps!=null)
					ps.close();
				if(rs!=null)
					rs.close();
				if(con!=null)
					con.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return false;
	}

}
