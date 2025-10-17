package com.hcl.sprbootdemo.service;

import java.util.List;
import com.hcl.sprbootdemo.payload.ProductDTO;

public interface ProductService {
	public ProductDTO addProduct(ProductDTO product);

	public List<ProductDTO> getAllProducts();

	public ProductDTO updateProduct(Long productId, ProductDTO productDTO);

	public ProductDTO deleteProduct(Long productId);
//
//	public ProductDTO searchProductByKeyword(String keyword);
//	
	public ProductDTO getProductById(Long productId);
}


