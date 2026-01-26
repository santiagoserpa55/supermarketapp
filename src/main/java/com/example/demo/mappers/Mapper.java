package com.example.demo.mappers;

import java.util.stream.Collectors;

import com.example.demo.dto.DetalleVentaDTO;
import com.example.demo.dto.ProductDTO;
import com.example.demo.dto.SucursalDTO;
import com.example.demo.dto.VentaDTO;
import com.example.demo.model.Product;
import com.example.demo.model.Sucursal;
import com.example.demo.model.Venta;

public class Mapper {
	//crear producto
	//mapeo productdto a entidad, con el fin de evitar crear el builder en la entidad y evitar duplicidad
	public static Product toEntity(ProductDTO dto) {
		return new Product(
				dto.getName(),
				dto.getCategory(),
				dto.getPrice(),
				dto.getCantidad()
				);
	}
	
	//update product
	public static void updateEntityProduct(ProductDTO dto, Product entity) {
	    entity.setName(dto.getName());
	    entity.setCategory(dto.getCategory());
	    entity.setPrecioActual(dto.getPrice());
	    entity.setCantidad(dto.getCantidad());
	}
		
	// mapeo de producto a productoDTO (getallProducts)
	public static ProductDTO toDTO(Product product) {
		if (product == null)
			return null;

		return ProductDTO.builder()
				.id(product.getId())
				.name(product.getName())
				.category(product.getCategory())
				.price(product.getPrecioActual())
				.cantidad(product.getCantidad())
				.build();
	}
	
	// mapeo venta a ventaDTO
	public static VentaDTO toDTO(Venta venta) {
		if (venta == null)
			return null;

		var detalle = venta.getDetalle().stream()
				.map(det -> DetalleVentaDTO.builder()
						.id(det.getProduct().getId())
						.nameProduct(det.getProduct().getName())
						.cantProduct(det.getCantidad())
						.price(det.getPrecio())
						.subTotal(det.getPrecio() * det.getCantidad())
						.build()
				).collect(Collectors.toList());
		var total = detalle.stream().map(DetalleVentaDTO::getSubTotal).reduce(0.0, Double::sum);
		
		return VentaDTO.builder()
				.id(venta.getId())
				.fecha(venta.getFecha())
				.idSucursal(venta.getSucursal().getId())
				.estado(venta.getEstado())
				.detalle(detalle)
				.total(total)
				.build();
				
	}

	// mapeo sucursal a sucursalDTO
	public static SucursalDTO toDTO(Sucursal sucursal) {
		if (sucursal == null) return null;
		
		return SucursalDTO.builder()
				.id(sucursal.getId())
				.name(sucursal.getName())
				.address(sucursal.getAddress())
				.build();
	}
	
}
