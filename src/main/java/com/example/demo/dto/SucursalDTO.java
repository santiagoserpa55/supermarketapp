package com.example.demo.dto;

public class SucursalDTO {

	private Long id;
	private String name;
	private String address;

	public SucursalDTO() {
	}

	private SucursalDTO(Builder builder) {
		this.id = builder.id;
		this.name = builder.name;
		this.address = builder.address;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private Long id;
		private String name;
		private String address;

		public Builder id(Long id) {
			this.id = id;
			return this;
		}

		public Builder name(String name) {
			this.name = name;
			return this;
		}

		public Builder address(String address) {
			this.address = address;
			return this;
		}

		public SucursalDTO build() {
			return new SucursalDTO(this);
		}

	}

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

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

}
