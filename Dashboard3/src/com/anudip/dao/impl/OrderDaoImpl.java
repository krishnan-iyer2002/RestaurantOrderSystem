package com.anudip.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import com.anudip.dao.OrderDao;
import com.anudip.utility.DbConnection;

public class OrderDaoImpl implements OrderDao {
	
	private Connection con = null;
	private PreparedStatement ps = null;
	private ResultSet rs = null;
	
	@Override
	public boolean bookOrderFromCart(int userID) {
		boolean success = false;
		double totalCartPrice = 0.0;
		
		try {
			con = DbConnection.establishConnetion();
			con.setAutoCommit(false);
			
			//Get Cart items with product details
			ps = con.prepareStatement(
					"Select c.cart_id, c.food_id, c.quantity AS cart_qty, p.quantity AS stock, p.price From tbl_cart c "
					+ "Join tbl_food p on c.food_id = p.food_id "
					+ "Where c.user_id = ?"
					);
			ps.setInt(1, userID);
			rs = ps.executeQuery();
			
			boolean hasItems = false;
			
			while(rs.next()) {
				
				hasItems = true;
				
				int cartID = rs.getInt("cart_id");
				int foodID = rs.getInt("food_id");
				int stock = rs.getInt("stock");
				double price = rs.getDouble("price");
				int cartQuantity = rs.getInt("cart_qty");
				
				//Check if Enough Stock
				if(cartQuantity > stock) {
					System.out.println("Not Enough Stock for Product ID: "+foodID);
					con.rollback();
					return false;
				}
				
				Double totalPrice = price * cartQuantity;
				totalCartPrice += totalPrice;
				
				//Insert Into Order Table
				PreparedStatement psOrder = con.prepareStatement(
						"Insert into tbl_order (user_id, food_id, order_date, order_status, price, quantity) Values (?,?,?,?,?,?)"
						);
				psOrder.setInt(1, userID);
				psOrder.setInt(2, foodID);
				psOrder.setDate(3, java.sql.Date.valueOf(LocalDate.now()));
				psOrder.setString(4, "Booked");
				psOrder.setDouble(5, totalPrice);
				psOrder.setInt(6, cartQuantity);
				
				int inserted = psOrder.executeUpdate();
				if(inserted <= 0) {
					con.rollback();
					return false;
				}
				
				//Update product Stock
				PreparedStatement psUpdateStock = con.prepareStatement("Update tbl_food set quantity = ? where food_id = ?");
				psUpdateStock.setInt(1, stock - cartQuantity);
				psUpdateStock.setInt(2, foodID);
				psUpdateStock.executeUpdate();
				
				//Remove from cart
				PreparedStatement psDeleteCart = con.prepareStatement("delete from tbl_cart where cart_id = ?");
				psDeleteCart.setInt(1, cartID);
				psDeleteCart.executeUpdate();
			}
			
			if(!hasItems) {
				System.out.println("Cart is Empty. Nothing to book.");
				return false;
			}
			
			//Commit all operations
			con.commit();
			success = true;
			
			//Show total cart price after success
			System.out.println("Order booked successfully! Total Price: ₹" +totalCartPrice);
			
		}catch (Exception e) {
			try {
				if(con!=null)
					con.rollback();	
			} catch (Exception e2) {
				e2.printStackTrace();
			}
			e.printStackTrace();
		}finally {
			try {
				if(con!=null)
					con.close();
				if(ps!=null)
					ps.close();
				if(rs!=null)
					rs.close();
			} catch (Exception e3) {
				e3.printStackTrace();
			}
		}
		return success;
	}

	@Override
	public boolean deleteOrder(int id) {
		boolean success = false;
		
		try {
			con = DbConnection.establishConnetion();
			con.setAutoCommit(false);
			
			//Get food ID and quantity from Order table
			ps = con.prepareStatement("Select food_id, quantity from tbl_order where order_id = ? AND order_status != 'Cancelled' ");
			ps.setInt(1, id);
			rs = ps.executeQuery();
			
			if(!rs.next()) {
				System.out.println("Order Not Found.");
				con.rollback();
				return false;
			}
			
			int foodID = rs.getInt("food_id");
			int quantityToRestore = rs.getInt("quantity");
			
			//Get Current Stock
			PreparedStatement psGetStock = con.prepareStatement("Select quantity from tbl_food where food_id = ?");
			psGetStock.setInt(1, foodID);
			ResultSet rsStock = psGetStock.executeQuery();
			rsStock.next();
			int currentStock = rsStock.getInt("quantity");
			
			//Restore Stock
			PreparedStatement psUpdateStock = con.prepareStatement("Update tbl_food set quantity = ? where food_id = ?");
			psUpdateStock.setInt(1, currentStock + quantityToRestore);
			psUpdateStock.setInt(2, foodID);
			psUpdateStock.executeUpdate();
			
			//Update Order Status to Cancelled
			PreparedStatement psCancelOrder = con.prepareStatement("Update tbl_order set order_status = 'Cancelled' where order_id = ?");
			psCancelOrder.setInt(1, id);
			psCancelOrder.executeUpdate();
			
			con.commit();
			success = true;
			
		} catch (Exception e) {
			try {
				con.rollback();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
			e.printStackTrace();
		}finally {
			try {
				if(con!=null)
					con.close();
				if(ps!=null)
					ps.close();
				if(rs!=null)
					rs.close();
			} catch (Exception e3) {
				e3.printStackTrace();
			}
		}
		return success;
	}

}
