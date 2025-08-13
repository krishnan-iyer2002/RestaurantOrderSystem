package com.anudip.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.anudip.dao.ProductDao;
import com.anudip.dto.ProductDTO;
import com.anudip.utility.DbConnection;

public class ProductDaoImpl implements ProductDao {
	
	private Connection con = null;
	private PreparedStatement ps = null;
	private ResultSet rs = null;

	@Override
	public boolean saveProduct(ProductDTO product) {
		try {
			con = DbConnection.establishConnetion();
			String query = "Insert into tbl_food (food_name,price,quantity,description) Values (?,?,?,?)";
			ps = con.prepareStatement(query);
			ps.setString(1, product.getProduct_name());
			ps.setDouble(2, product.getPrice());
			ps.setInt(3, product.getQuantity());
			ps.setString(4, product.getDescription());
			
			int rows = ps.executeUpdate();
			if(rows > 0) {
				return true;
			}else {
				return false;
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
			}catch (Exception e2){
				e2.printStackTrace();
			}
		}
		return false;
	}

	@Override
	public boolean deleteProduct(int id) {
		try {
			con = DbConnection.establishConnetion();
			ps = con.prepareStatement("delete from tbl_food where food_id=?");
			ps.setInt(1, id);
			
			int rows = ps.executeUpdate();
			if(rows>0) {
				return true;
			}else {
				return false;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				if(ps!=null) {
					ps.close();
				}
				if(rs!=null) {
					rs.close();
				}
				if(con!=null) {
					con.close();
				}
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return false;
	}

	@Override
	public boolean updateProduct(ProductDTO product) {
		try {
			con = DbConnection.establishConnetion();
			ps = con.prepareStatement("update tbl_food set food_name=?, price=?, quantity=?, description=? where food_id=?");
			ps.setString(1, product.getProduct_name());
			ps.setDouble(2, product.getPrice());
			ps.setInt(3, product.getQuantity());
			ps.setString(4, product.getDescription());
			ps.setInt(5, product.getId());
			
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

	@Override
	public List<ProductDTO> fetchAllProducts() {
		List<ProductDTO> products = new ArrayList<>();
		try {
			con = DbConnection.establishConnetion();
			ps = con.prepareStatement("Select * from tbl_food");
			rs = ps.executeQuery();
			
			while(rs.next()) {
				products.add(new ProductDTO(
						rs.getInt("food_id"), 
						rs.getString("food_name"), 
						rs.getDouble("price"), 
						rs.getInt("quantity"), 
						rs.getString("description")));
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
		return products;
	}

	@Override
	public ProductDTO fetchProductById(int id) {
		try {
			con = DbConnection.establishConnetion();
			ps = con.prepareStatement("select * from tbl_food where food_id = ?");
			ps.setInt(1, id);
			rs = ps.executeQuery();
			
			if(rs.next()) {
				return new ProductDTO(
						rs.getInt("food_id"),
						rs.getString("food_name"), 
						rs.getDouble("price"), 
						rs.getInt("quantity"), 
						rs.getString("description"));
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
		
		return null;
	}

	@Override
	public int getProductQuantity(int id) {
		
		int quantity = -1;
		try {
			con = DbConnection.establishConnetion();
			ps = con.prepareStatement("Select quantity from tbl_food where food_id = ?");
			ps.setInt(1, id);
			rs = ps.executeQuery();
			
			if(rs.next()) {
				quantity = rs.getInt("quantity");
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
		return quantity;
	}
	
	
}
