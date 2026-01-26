package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.ProductDTO;

public interface IProductService {

	List<ProductDTO> getProducts();

	ProductDTO createProduct(ProductDTO productDTO);

	ProductDTO updateProduct(Long id, ProductDTO productDTO);

	void deleteProduct(Long id);
}
