package com.anudip.controller;

import java.util.List;

import com.anudip.dto.ProductDTO;
import com.anudip.service.ProductService;
import com.anudip.service.impl.ProductServiceImpl;

public class ProductController {
	
	ProductService productservice = new ProductServiceImpl();
	
	public boolean saveProductRecord(ProductDTO product) {
        return productservice.addProduct(product);
    }
	
	public boolean deleteProduct(int id) {
		return productservice.deleteProduct(id);
	}
	
	public boolean updateProduct(ProductDTO product) {
		return productservice.updateProduct(product);
	}
	
	public List<ProductDTO> showAllProducts(){
		return productservice.getAllProducts();
	}
	
	public ProductDTO showProductById(int id) {
		return productservice.getProductById(id);	
	}
	
	public int getQuantity(int id) {
		return productservice.getProductQuantity(id);
	}
}
