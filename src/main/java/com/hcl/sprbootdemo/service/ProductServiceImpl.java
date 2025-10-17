package com.hcl.sprbootdemo.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.hcl.sprbootdemo.entity.Products;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hcl.sprbootdemo.exception.ResourceAlreadyExistsException;
import com.hcl.sprbootdemo.exception.ResourceNotFoundException;
import com.hcl.sprbootdemo.payload.ProductDTO;
import com.hcl.sprbootdemo.repository.ProductsRepository;



@Service
@Transactional
public class ProductServiceImpl implements ProductService {

	@Autowired
	ProductsRepository productRepository;

	@Autowired
	ModelMapper modelMapper;

	@Override
	public ProductDTO addProduct(ProductDTO productDTO) {
		if(productRepository.existsByProductNameIgnoreCase(productDTO.getProductName())) {
			throw new ResourceAlreadyExistsException("Product", "productName", productDTO.getProductName());
		}
		Products product = modelMapper.map(productDTO, Products.class);
		Products savedProduct = productRepository.save(product);
		return modelMapper.map(savedProduct, ProductDTO.class);
	}

	@Override
	public List<ProductDTO> getAllProducts() {
		List<Products> products = productRepository.findAll();
		List<ProductDTO> productDTOS = products.stream().map(product -> {
			return modelMapper.map(product, ProductDTO.class);
		}

		).collect(Collectors.toList());
		return productDTOS;
	}

	@Override
	public ProductDTO updateProduct(Long productId, ProductDTO productDTO) {
		Optional<Products> productTobeUpdated = productRepository.findById(productId);
		Products prod = null;
		if (productTobeUpdated.get() != null) {
			prod = productTobeUpdated.get();
			prod.setCategory(productDTO.getCategory());
			prod.setProductName(productDTO.getProductName());
			prod.setBrandName(productDTO.getBrandName());
			prod.setQuantity(productDTO.getQuantity());
			prod.setPrice(productDTO.getPrice());
			prod.setDiscount(productDTO.getDiscount());
			prod.setSpecialPrice(productDTO.getSpecialPrice());
		}

		Products savedProduct = productRepository.save(prod);
		return modelMapper.map(savedProduct, ProductDTO.class);
	}

	@Override
	public ProductDTO deleteProduct(Long productId) {
		Products product = productRepository.findById(productId)
		//.orElseThrow(() -> new RuntimeException("PRoduct NOT found with ID :" + productId));
		.orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));
		productRepository.delete(product);
		System.out.println("Product " + productId + " deleted successfully !!!");
		return modelMapper.map(product, ProductDTO.class);
	}

//	@Override
//	public Product searchProductByKeyword(String keyword) {
//
//		return null;
//	}
//
	@Override
	public ProductDTO getProductById(Long productId) {

		Products product = productRepository.findById(productId)
				.orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));
		return modelMapper.map(product, ProductDTO.class);

	}

}
