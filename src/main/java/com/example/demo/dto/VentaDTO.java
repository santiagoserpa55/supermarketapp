package com.example.demo.dto;

import java.time.LocalDate;
import java.util.List;

public class VentaDTO {
	private Long id;
	private LocalDate fecha;
	private String estado;
	private Long idSucursal;
	private List<DetalleVentaDTO> detalle;
	private Double total;
	
	public VentaDTO() {
		
	}
	
	public VentaDTO(Builder builder) {
		this.id = builder.id;
		this.fecha = builder.fecha;
		this.estado = builder.estado;
		this.idSucursal = builder.idSucursal;
		this.detalle = builder.detalle;
		this.total = builder.total;
	}

	public static Builder builder() {
		return new Builder();
	}
	
	public static class Builder {
		private Long id;
		private LocalDate fecha;
		private String estado;
		private Long idSucursal;
		private List<DetalleVentaDTO> detalle;
		private Double total;
		
		public Builder id(Long id){
			this.id = id;
			return this;
		}

		public Builder fecha(LocalDate fecha) {
			this.fecha = fecha;
			return this;
		}
		
		public Builder estado(String estado) {
			this.estado = estado;
			return this;
		}

		public Builder idSucursal(Long idSucursal) {
			this.idSucursal = idSucursal;
			return this;
		}

		public Builder detalle(List<DetalleVentaDTO> detalle) {
			this.detalle = detalle;
			return this;
		}
		
		public Builder total(Double total) {
			this.total = total;
			return this;
		}

		public VentaDTO build() {
			return new VentaDTO(this);
		}
		
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Long getIdSucursal() {
		return idSucursal;
	}

	public void setIdSucursal(Long idSucursal) {
		this.idSucursal = idSucursal;
	}

	public List<DetalleVentaDTO> getDetalle() {
		return detalle;
	}

	public void setDetalle(List<DetalleVentaDTO> detalle) {
		this.detalle = detalle;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}
}
