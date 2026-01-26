package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.VentaDTO;

public interface IVentaService {
	List<VentaDTO> getVentas();

	VentaDTO createVenta(VentaDTO ventaDTO);

	VentaDTO updateVenta(Long id, VentaDTO ventaDTO);

	void deleteVenta(Long id);

}
