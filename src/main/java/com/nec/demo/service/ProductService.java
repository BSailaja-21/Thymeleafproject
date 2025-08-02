package com.nec.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nec.demo.entity.Product;
import com.nec.demo.repository.ProductRepository;

@Service

public class ProductService {
	@Autowired
	private ProductRepository repository;
	
	
	public List<Product> getAll(){
		return repository.findAll();		
	}
	public void saveProduct(Product prod) {
		repository.save(prod);
	}
	public void deleteProductById(Long id) {
		repository.deleteById(id);
	}
	public Product getProductById(Long id) {
		return repository.findById(id).orElse(null);
		
	}

}
