package com.nec.demo.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.nec.demo.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

	

}
