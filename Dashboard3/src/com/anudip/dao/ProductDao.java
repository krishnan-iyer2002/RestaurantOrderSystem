package com.anudip.dao;

import java.util.List;

import com.anudip.dto.ProductDTO;

public interface ProductDao {
	public boolean saveProduct(ProductDTO product);
	public boolean deleteProduct(int id);
	public boolean updateProduct(ProductDTO product);
	public List<ProductDTO> fetchAllProducts();
	public ProductDTO fetchProductById(int id);
	public int getProductQuantity(int id);
}
