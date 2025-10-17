package com.hcl.sprbootdemo.repository;

import com.hcl.sprbootdemo.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductsRepository extends JpaRepository<Products, Long>{
	public boolean existsByProductNameIgnoreCase(String productName);
}
