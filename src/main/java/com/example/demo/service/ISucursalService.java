package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.SucursalDTO;

public interface ISucursalService {
	List<SucursalDTO> getSucursales();

	SucursalDTO createSucursal(SucursalDTO sucursalDTO);

	SucursalDTO updateSucursal(Long id, SucursalDTO sucursalDTO);

	void deleteSucursal(Long id);

}
