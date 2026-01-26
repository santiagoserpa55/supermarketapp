package com.example.demo.dto;

public class DetalleVentaDTO {

	private Long id;
	private String nameProduct;
	private Integer cantProduct;
	private Double price;
	private Double subTotal;

	private DetalleVentaDTO(Builder builder) {
		this.id = builder.id;
		this.nameProduct = builder.nameProduct;
		this.cantProduct = builder.cantProduct;
		this.price = builder.price;
		this.subTotal = builder.subTotal;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private Long id;
		private String nameProduct;
		private Integer cantProduct;
		private Double price;
		private Double subTotal;

		public Builder id(Long id) {
			this.id = id;
			return this;
		}

		public Builder nameProduct(String nameProduct) {
			this.nameProduct = nameProduct;
			return this;
		}

		public Builder cantProduct(Integer cantProduct) {
			this.cantProduct = cantProduct;
			return this;
		}

		public Builder price(Double price) {
			this.price = price;
			return this;
		}

		public Builder subTotal(Double subTotal) {
			this.subTotal = subTotal;
			return this;
		}

		public DetalleVentaDTO build() {
			return new DetalleVentaDTO(this);
		}
	}

	// get and set
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNameProduct() {
		return nameProduct;
	}

	public void setNameProduct(String nameProduct) {
		this.nameProduct = nameProduct;
	}

	public Integer getCantProduct() {
		return cantProduct;
	}

	public void setCantProduct(Integer cantProduct) {
		this.cantProduct = cantProduct;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Double getSubTotal() {
		return subTotal;
	}

	public void setSubTotal(Double subTotal) {
		this.subTotal = subTotal;
	}

}
