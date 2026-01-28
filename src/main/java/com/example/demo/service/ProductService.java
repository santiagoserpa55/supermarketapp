package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.example.demo.dto.ProductDTO;
import com.example.demo.exceptions.NotFoundException;
import com.example.demo.mappers.MapperProduct;
import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;

@Service
public class ProductService implements IProductService {

	private ProductRepository repo;

	public ProductService(ProductRepository repo) {
		this.repo = repo;
	}

	// findall devuelve producto, pero lo necesitamos en productoDTO
	// hacemos un mapeo
	@Override
	public List<ProductDTO> getProducts() {
		return repo.findAll().stream().map(MapperProduct::toDTO).toList();
	}

	@Override
	public ProductDTO createProduct(ProductDTO productDTO) {
		Product prod = MapperProduct.toEntity(productDTO);
		Product saved = repo.save(prod);
		return MapperProduct.toDTO(saved);
	}

	@Override
	public ProductDTO updateProduct(Long id, ProductDTO productDTO) {
		// verify if exists product
		Product prod = repo.findById(id).orElseThrow(() -> new NotFoundException("Product not found"));

		MapperProduct.updateEntityProduct(productDTO, prod);

		return MapperProduct.toDTO(repo.save(prod));
	}

	@Override
	public void deleteProduct(Long id) {
		// TODO Auto-generated method stub

	}

}
