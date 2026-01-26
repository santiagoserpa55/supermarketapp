package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.VentaDTO;
import com.example.demo.mappers.Mapper;
import com.example.demo.model.Venta;
import com.example.demo.repository.VentaRepository;

@Service
public class VentaService implements IVentaService {

	private VentaRepository repo;
	
	public VentaService(VentaRepository repo) {
		this.repo = repo;
	}

	@Override
	public List<VentaDTO> getVentas() {
		List<Venta> ventas = repo.findAll();
		List<VentaDTO> ventasDto = new ArrayList<>();
		
		VentaDTO dto;
		for (Venta v : ventas) {
			dto = Mapper.toDTO(v);
			ventasDto.add(dto);
		}
		return ventasDto;
	}

	@Override
	public VentaDTO createVenta(VentaDTO ventaDTO) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public VentaDTO updateVenta(Long id, VentaDTO ventaDTO) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteVenta(Long id) {
		// TODO Auto-generated method stub
		
	}

}
