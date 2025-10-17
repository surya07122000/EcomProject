package com.hcl.sprbootdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hcl.sprbootdemo.entity.Products;

@Repository
public interface ProductRepository extends JpaRepository<Products, Long>{
	public boolean existsByProductNameIgnoreCase(String productName);
}
