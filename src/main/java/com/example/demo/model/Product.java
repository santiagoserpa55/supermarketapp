package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String category;
	private Double price;
	private int cantidad;

	public Product() {
	}

	public Product(String name, String category, Double price, int cantidad) {
		this.name = name;
		this.category = category;
		this.price = price;
		this.cantidad = cantidad;
	}

	// get and sett

	public void setId(Long newVar) {
		id = newVar;
	}

	public Long getId() {
		return id;
	}

	public void setName(String newVar) {
		name = newVar;
	}

	public String getName() {
		return name;
	}

	public void setPrecioActual(double newVar) {
		price = newVar;
	}

	public double getPrecioActual() {
		return price;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

}
