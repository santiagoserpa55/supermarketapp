package com.example.demo.dto;

public class ProductDTO {

	private Long id;
	private String name;
	private String category;
	private Double price;
	private int cantidad;

	public ProductDTO() {
	}

	private ProductDTO(Builder builder) {
		this.id = builder.id;
		this.name = builder.name;
		this.category = builder.category;
		this.price = builder.price;
		this.cantidad = builder.cantidad;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private Long id;
		private String name;
		private String category;
		private Double price;
		private int cantidad;

		public Builder id(Long id) {
			this.id = id;
			return this;
		}

		public Builder name(String name) {
			this.name = name;
			return this;
		}

		public Builder category(String category) {
			this.category = category;
			return this;
		}

		public Builder price(Double price) {
			this.price = price;
			return this;
		}

		public Builder cantidad(int cantidad) {
			this.cantidad = cantidad;
			return this;
		}

		public ProductDTO build() {
			return new ProductDTO(this);
		}
	}
	// get and set

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

}
