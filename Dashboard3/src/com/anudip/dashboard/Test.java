package com.anudip.dashboard;

import java.util.*;

import com.anudip.controller.CartController;
import com.anudip.controller.OrderController;
import com.anudip.controller.ProductController;
import com.anudip.controller.UserController;
import com.anudip.dto.CartDTO;
import com.anudip.dto.ProductDTO;
import com.anudip.dto.UserDTO;

/*
 * Krishnan Iyer
 */
public class Test {

	public static void main(String args[]) {
		myUser();
	}

	private static void myUser() {
        Scanner s = new Scanner(System.in);
        int option = 0,optionUser = 0,optionProduct = 0,optionCart = 0, optionOrder = 0;
        UserController uc = new UserController();
        ProductController pc = new ProductController();
        CartController cc = new CartController();
        OrderController oc = new OrderController();
        
        do{
            System.out.println("Welcome to Dashboard\n=====================================");
            System.out.println("1. Select 1 for User\n2. Select 2 for Product\n3. Select 3 for Cart\n4. Select 4 for Order\n5. Select 5 for Exit");
            option = s.nextInt();
            switch(option){
            case 1:
                do{
                    System.out.println("1. Select 1 Add User\n2. Select 2 Delete User\n3. Select 3 Update User" +
                            "\n4. Select 4 to Show All User\n5. Select 5 to Show Any User\n6. Select 6 for Exit");
                    optionUser = s.nextInt();
                    switch(optionUser) {
                        case 1:
                        	System.out.println("Enter First Name ");
                        	String firstName = s.next();
                        	System.out.println("Enter Last Name ");
                        	String lastName = s.next();
                        	System.out.println("Enter Email ");
                        	String email = s.next();
                        	System.out.println("Enter Password ");
                        	String password = s.next();
                        	UserDTO user = new UserDTO(firstName, lastName, email, password);
                        	boolean isUserSaved = uc.saveUserRecord(user);
                        	if(isUserSaved) {
                        		System.out.println("Record saved successfully");
                        	}
                        	else {
                        		System.out.println("Record not saved ");
                        	}
                        	break;
                        case 2:
                        	System.out.println("Enter Email Id");
                        	String email1 = s.next();	
                          boolean isuserDelete = uc.deleteUserRecord(email1);
                          if(isuserDelete) {
                        	  System.out.println("User is Deleted");
                          }
                          else {
                        	  System.out.println("User is not Deleted");
                          }
                          
                            break;
                        case 3:
                        	System.out.println("Enter email");
                        	String email2 = s.next();
                        	System.out.println("Enter password");
                        	String password2 =s.next();
                        	
                          UserDTO user2 = new UserDTO(null, null, email2, password2);
                          boolean isuserUpdate = uc.updateUserRecord(user2);
                          if(isuserUpdate) {
                        	  System.out.println(" Password is Updated");
                          }
                          else {
                        	  System.out.println("Password is not Updated");
                          }
                          
                            break;
                        case 4:
                        	System.out.println("Show All User...");
                        	List<UserDTO> allUsers = uc.showAllUsers();
                        	if(allUsers.isEmpty()) {
                        		System.out.println("No uesers found");
                        	}else {
                        		for(UserDTO u : allUsers) {
                        			System.out.println(u);
                        		}
                        	}                               
                        	break;
                        case 5:
                        	System.out.println("Enter email");
                            String email3=s.next();
                            
                            UserDTO userSearch = uc.showUserRecord(email3);
                            System.out.println(userSearch);
                            break;
                        	
                            
                        case 6:
                            System.out.println("Exited from User Section Successfully...");
                            break;
                    }
                }while(optionUser != 6);
                break;
            case 2:
                do{
                    System.out.println("1. Select 1 Add Product\n2. Select 2 Delete Product\n3. Select 3 Update Product" +
                            "\n4. Select 4 to Show All Product\n5. Select 5 to Show Any Product\n6. Select 6 for Exit");
                    optionProduct = s.nextInt();
                    switch(optionProduct) {
                        case 1:
                            System.out.println("Enter product Name: ");
                            String product_name = s.next();
                            System.out.println("Enter Product Price: ");
                            double product_price = s.nextDouble();
                            System.out.println("Enter Product Quantity: ");
                            int product_Quantity = s.nextInt();
                            System.out.println("Enter Product Description: ");
                            String product_desc = s.next();
                            s.nextLine();
                            ProductDTO newProduct = new ProductDTO(product_name, product_price,product_Quantity,product_desc);
                            boolean isSaved = pc.saveProductRecord(newProduct);
                            if(isSaved) {
                            	System.out.println("Product saved successfully");
                            }else {
                            	System.out.println("Failed to add product");
                            }
                            break;
                        case 2:
                            System.out.println("Enter product id to delete: ");
                            int product_id = s.nextInt();
                            boolean isDelete = pc.deleteProduct(product_id);
                            if(isDelete) {
                            	System.out.println("Enterd id "+product_id+" is deleted from the database");
                            }else {
                            	System.out.println("Product not found ");
                            }
                            break;
                        case 3:
                            System.out.println("Enter product id to update");
                            int id = s.nextInt();
                            System.out.println("Enter new name:");
                            String newName = s.next();
                            System.out.println("Enter new price: ");
                            double newPrice = s.nextDouble();
                            System.out.println("Enter new quantity: ");
                            int newQuantity = s.nextInt();
                            System.out.println("Enter new description");
                            String newDesc = s.next();
                            s.nextLine();
                            
                            ProductDTO productdto = new ProductDTO(id,newName, newPrice, newQuantity, newDesc);
                            boolean isUpdate = pc.updateProduct(productdto);
                            if(isUpdate)
                            	System.out.println("Product updated Successfully");
                            else
                            	System.out.println("Updating failed...");
                            
                            break;
                        case 4:
                        	List<ProductDTO> allProducts = pc.showAllProducts();
                            if(allProducts.isEmpty())
                            	System.out.println("No product found");
                            else
                            	for(ProductDTO product: allProducts) {
                            		System.out.println(product);
                            	}
                            break;
                        case 5:
                            System.out.println("Enter product ID to view:");
                            int viewID = s.nextInt();
                            ProductDTO product = pc.showProductById(viewID);
                            if(product!=null) {
                            	System.out.println(product);
                            }else {
                            	System.out.println("Product not found.");
                            }
                            break;
                        case 6:
                            System.out.println("Exited from Product Section Successfully...");
                            break;
                    }
                }while(optionProduct != 6);
                break;
            case 3:
                do{
                    System.out.println("1. Select 1 Add to Cart\n2. Select 2 Delete From Cart\n3. Select 3 for Exit\"");
                    optionCart = s.nextInt();
                    switch(optionCart) {
                        case 1:
                            System.out.println("Enter Product ID add to cart");
                            int product_id = s.nextInt();
                            System.out.println("Enter User ID add to cart");
                            int user_id = s.nextInt();
                            System.out.println("Enter quantity ");
                            int quantity = s.nextInt();
                            
                            int availableQuantity = pc.getQuantity(product_id);
                            
                            if(availableQuantity == -1) {
                            	System.out.println("Product not found");
                            }else if(availableQuantity < quantity) {
                            	System.out.println("Entered quantity exceeds available stock "+availableQuantity+ " .");
                            }else {
                            	CartDTO cartdto = new CartDTO(product_id, user_id, quantity);
                            	if(cc.addProductToCart(cartdto)) {
                                	System.out.println("Item added to cart");
                                }else {
                                	System.out.println("Failed to add product to cart.");
                                }
                            }
                            break;
                        case 2:
                            System.out.println("Enter Cart ID to delete");
                            int CartID = s.nextInt();
                            if(cc.deleteProductFromCart(CartID)) {
                            	System.out.println("Item deleted from cart");
                            }else {
                            	System.out.println("Failed to delete item");
                            }
                            break;
                        case 3:
                            System.out.println("Exited from Cart Section Successfully...");
                            break;
                    }
                }while(optionCart != 3);
                break;
            case 4:
                do{
                    System.out.println("1. Select 1 to Book an Order\n2. Select 2 to Cancel an Order\n3. Select 3 for Exit\"");
                    optionOrder = s.nextInt();
                    switch(optionOrder) {
                        case 1:
                            System.out.println("Enter user ID");
                            int userId = s.nextInt();
                            
                            if(oc.bookOrder(userId)) {
                            	System.out.println("Order booked successfuly from cart");
                            }else {
                            	System.out.println("Failed to book the order");
                            }
                            break;
                        case 2:
                            System.out.println("Enter Order ID to Cancel");
                            int orderID1 = s.nextInt();
                            
                            if(oc.cancelOrder(orderID1)) {
                            	System.out.println("Order Canceled and Stock Restored Successfully");
                            }else {
                            	System.out.println("Failed to cancel order.");
                            }
                            break;
                        case 3:
                            System.out.println("Exited from Order Section Successfully...");
                            break;
                    }
                }while(optionOrder != 3);
                break;
            case 5:
                System.out.println("Case 5 Executed...");
                System.out.println("Exited Successfully...");
                s.close();
                System.exit(0);
                break;
        }
    }while(option != 5);
}

}
