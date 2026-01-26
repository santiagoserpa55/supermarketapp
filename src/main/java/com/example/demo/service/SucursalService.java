package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.SucursalDTO;
import com.example.demo.mappers.Mapper;
import com.example.demo.model.Sucursal;
import com.example.demo.repository.SucursalRepository;

@Service
public class SucursalService implements ISucursalService {

	private SucursalRepository repo;

	public SucursalService(SucursalRepository repo) {
		this.repo = repo;
	}

	@Override
	public List<SucursalDTO> getSucursales() {
		return repo.findAll().stream().map(Mapper::toDTO).toList();
	}

	@Override
	public SucursalDTO createSucursal(SucursalDTO sucursalDTO) {
		Sucursal suc = Sucursal.builder()
				.name(sucursalDTO.getName())
				.address(sucursalDTO.getAddress())
				.build();
		return Mapper.toDTO(repo.save(suc));
	}

	@Override
	public SucursalDTO updateSucursal(Long id, SucursalDTO sucursalDTO) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteSucursal(Long id) {
		// TODO Auto-generated method stub

	}

}
