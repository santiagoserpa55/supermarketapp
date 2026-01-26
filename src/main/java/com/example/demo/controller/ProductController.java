package com.example.demo.controller;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ProductDTO;
import com.example.demo.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	
	@Autowired
	private ProductService prodService;
	
	@GetMapping
	public ResponseEntity<List<ProductDTO>> getProducts(){
		return ResponseEntity.ok(prodService.getProducts());
	}
	
	@PostMapping
	public ResponseEntity<ProductDTO> saveProduct(
			@RequestBody ProductDTO prodDTO) {
		ProductDTO creado = prodService.createProduct(prodDTO);
		return ResponseEntity.created(URI.create("/api/products" + creado.getId())).body(creado);
	}
	//actualiza el producto y devuelve un 204 es igual a exitoso sin cuerpo
	@PutMapping("/{id}")
	public ResponseEntity<ProductDTO> updateProduct(
			@PathVariable("id") Long id,
			@RequestBody ProductDTO dto) {
		return ResponseEntity.status(204).body((prodService.updateProduct(id, dto)));
	}
}
