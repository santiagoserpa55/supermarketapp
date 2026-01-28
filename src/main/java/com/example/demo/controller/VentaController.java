package com.example.demo.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.VentaDTO;
import com.example.demo.service.IVentaService;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {
	
	private IVentaService ventaService;

	public VentaController(IVentaService ventaService) {
		this.ventaService = ventaService;
	}

	
	@GetMapping
	public ResponseEntity<List<VentaDTO>> getVentas() {
		return ResponseEntity.ok(ventaService.getVentas());	
	}
	

}
