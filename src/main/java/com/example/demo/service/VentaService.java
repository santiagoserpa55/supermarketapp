package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.VentaDTO;
import com.example.demo.mappers.MapperProduct;
import com.example.demo.model.Venta;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.SucursalRepository;
import com.example.demo.repository.VentaRepository;

@Service
public class VentaService implements IVentaService {

	private VentaRepository repoVenta;
	private ProductRepository repoProduct;
	private SucursalRepository repoSuc;

	public VentaService(VentaRepository repo, ProductRepository repoProd, SucursalRepository repoSuc) {
		this.repoVenta = repo;
		this.repoProduct = repoProd;
		this.repoSuc = repoSuc;

	}

	@Override
	public List<VentaDTO> getVentas() {
		List<Venta> ventas = repoVenta.findAll();
		List<VentaDTO> ventasDto = new ArrayList<>();

		VentaDTO dto;
		for (Venta v : ventas) {
			dto = MapperProduct.toDTO(v);
			ventasDto.add(dto);
		}
		return ventasDto;
	}

	@Override
	public VentaDTO createVenta(VentaDTO ventaDTO) {
		// verify if exists product, sucursal 		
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
