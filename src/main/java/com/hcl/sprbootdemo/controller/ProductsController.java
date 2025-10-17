package com.hcl.sprbootdemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.sprbootdemo.payload.ProductDTO;
import com.hcl.sprbootdemo.service.ProductService;



@RestController
@RequestMapping("/api")
public class ProductsController {
	
	@Autowired
	ProductService productService;
	
	@GetMapping("/public/hello")
	public String helloMethod() {
		return "Hello  All ";
	}
	
	@PostMapping("/admin/product")
	public ResponseEntity<ProductDTO> addProduct(@RequestBody ProductDTO productDTO) {
		System.out.println("To Add" + productDTO);
		ProductDTO savedProductDTO = productService.addProduct(productDTO);
		return new ResponseEntity<ProductDTO>(savedProductDTO, HttpStatus.CREATED);
		
	}
	@GetMapping("/public/products")
	public ResponseEntity<List<ProductDTO>> getAllProducts(){		
		List<ProductDTO> prodList = productService.getAllProducts();
		return new ResponseEntity<List<ProductDTO>>(prodList, HttpStatus.OK);
	}
	
	@PutMapping("/admin/products/{productId}")
	public ResponseEntity<ProductDTO> updateProduct(@PathVariable Long productId,@RequestBody ProductDTO productDTO) {
		ProductDTO savedProductDTO = productService.updateProduct(productId, productDTO);
		return new ResponseEntity<ProductDTO>(savedProductDTO, HttpStatus.OK);		
	}
	
	@DeleteMapping("/admin/products/{productId}")
	public ResponseEntity<ProductDTO> deleteProduct(@PathVariable Long productId) {

		ProductDTO prod = productService.deleteProduct(productId);
		return new ResponseEntity<>(prod, HttpStatus.OK);		
	}
}
