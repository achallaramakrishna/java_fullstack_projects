package com.training.model;

import javax.persistence.*;

@Entity
@Table(name="laptops")
public class Laptop {

	@Id
	@Column(name="laptop_id")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int laptopId;
	
	@Column(name="brand")
	private String brand;
	
	@Column(name="model")
	private String model;
	
	@OneToOne
	@JoinColumn(name="emp_id")
	private Employee employee;

	public int getLaptopId() {
		return laptopId;
	}

	public void setLaptopId(int laptopId) {
		this.laptopId = laptopId;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public Laptop(int laptopId, String brand, String model, Employee employee) {
		super();
		this.laptopId = laptopId;
		this.brand = brand;
		this.model = model;
		this.employee = employee;
	}

	public Laptop(String brand, String model, Employee employee) {
		this.brand = brand;
		this.model = model;
		this.employee = employee;
	}
	
	
	
}
