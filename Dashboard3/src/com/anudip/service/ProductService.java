package com.anudip.service;

import java.util.List;

import com.anudip.dto.ProductDTO;

public interface ProductService {
	boolean addProduct(ProductDTO product);
    boolean deleteProduct(int id);
    boolean updateProduct(ProductDTO product);
    List<ProductDTO> getAllProducts();
    ProductDTO getProductById(int id);
    int getProductQuantity(int id);
}
