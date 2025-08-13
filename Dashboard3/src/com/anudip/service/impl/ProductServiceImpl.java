package com.anudip.service.impl;

import java.util.List;

import com.anudip.dao.ProductDao;
import com.anudip.dao.impl.ProductDaoImpl;
import com.anudip.dto.ProductDTO;
import com.anudip.service.ProductService;

public class ProductServiceImpl implements ProductService{
	
	ProductDao productdao = new ProductDaoImpl();

	@Override
	public boolean addProduct(ProductDTO product) {
		return productdao.saveProduct(product);
	}

	@Override
	public boolean deleteProduct(int id) {
		return productdao.deleteProduct(id);
	}

	@Override
	public boolean updateProduct(ProductDTO product) {
		return productdao.updateProduct(product);
	}

	@Override
	public List<ProductDTO> getAllProducts() {
		return productdao.fetchAllProducts();
	}

	@Override
	public ProductDTO getProductById(int id) {
		return productdao.fetchProductById(id);
	}

	@Override
	public int getProductQuantity(int id) {
		return productdao.getProductQuantity(id);
	}
	
}
