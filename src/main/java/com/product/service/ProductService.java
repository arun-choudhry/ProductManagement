package com.product.service;

import com.product.repository.ProductRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.product.model.Product;

@Service
public class ProductService {

	@Autowired
	ProductRepository productRepository;
	
	public boolean addProduct(Product product) {
		return productRepository.save(product)!=null;
	}
	public List<Product> getAllProducts() {
		return productRepository.findAll();
	}
	public boolean updateProduct(Product product) {
		return productRepository.save(product)!=null;
	}
}
