package com.example.demo.mappers;

import com.example.demo.dto.SucursalDTO;
import com.example.demo.model.Sucursal;

public class MapperSucursal {

	// mapeo sucursal a sucursalDTO
	public static SucursalDTO toDTO(Sucursal sucursal) {
		if (sucursal == null)
			return null;

		return SucursalDTO.builder()
				.id(sucursal.getId())
				.name(sucursal.getName())
				.address(sucursal.getAddress())
				.build();
	}

	// create sucursal -> dto to entity
	public static Sucursal toEntity(SucursalDTO sucursalDTO) {
		return new Sucursal(
				sucursalDTO.getName(),
				sucursalDTO.getAddress());

	}

	// update sucursal
	public static void updateEntity(SucursalDTO sucursalDTO, Sucursal sucEntity) {
		sucEntity.setName(sucursalDTO.getName());
		sucEntity.setAddress(sucursalDTO.getAddress());
	}

}
