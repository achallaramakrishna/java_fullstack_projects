package com.training.model;
import javax.persistence.*;

@Entity
@Table(name="employees")
public class Employee {
	
	@Id
	@Column(name="emp_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int empId;
	
	@Column(name="emp_name")
	private String empName;
	
	@Column(name="salary")
	private double salary;
	
   public Employee(String empName, double salary) {
       this.empName = empName;
       this.salary = salary;
   }

   @OneToOne(mappedBy="employee")
   private Laptop laptop;
   
   

	public Laptop getLaptop() {
	return laptop;
}

public void setLaptop(Laptop laptop) {
	this.laptop = laptop;
}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", salary=" + salary + "]";
	}
	

	
}

