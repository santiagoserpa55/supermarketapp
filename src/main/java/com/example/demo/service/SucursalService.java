package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.example.demo.dto.SucursalDTO;
import com.example.demo.exceptions.NotFoundException;
import com.example.demo.exceptions.RequestValidationException;
import com.example.demo.mappers.MapperSucursal;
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
		return repo.findAll().stream().map(MapperSucursal::toDTO).toList();
	}

	@Override
	public SucursalDTO createSucursal(SucursalDTO sucursalDTO) {
		validateSucursal(sucursalDTO);
		Sucursal suc = MapperSucursal.toEntity(sucursalDTO);
		Sucursal saved = repo.save(suc);
		return MapperSucursal.toDTO(saved);
	}

	@Override
	public SucursalDTO updateSucursal(Long id, SucursalDTO sucursalDTO) {
		validateSucursal(sucursalDTO);
		// valid if exists suc
		Sucursal suc = repo.findById(id).orElseThrow(() -> new NotFoundException("Sucursal no existe"));
		MapperSucursal.updateEntity(sucursalDTO, suc);
		return MapperSucursal.toDTO(repo.save(suc));
	}

	@Override
	public void deleteSucursal(Long id) {
		// TODO Auto-generated method stub

	}

	// validations

	private void validateSucursal(SucursalDTO sucDto) {
		if (!StringUtils.hasText(sucDto.getName()) || !StringUtils.hasText(sucDto.getAddress())) {
			throw new RequestValidationException("Sucursal name and address are required");
		}
	}

}
