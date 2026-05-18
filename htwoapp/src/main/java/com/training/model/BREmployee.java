package com.training.model;
import javax.persistence.*;;

@Entity
@Table(name="employees")
public class BREmployee {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="emp_id")
	private int empId;
	
	
	@Column(name="emp_name")
	private String empName;
	
	@Column(name="salary")
	private double salary;
	
	@ManyToOne
	@JoinColumn(name="dept_id")
	private BRDepartment department;

	public BREmployee(String string, int i, BRDepartment dept) {
		this.empName = string;
		this.salary = i;
		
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

	public BRDepartment getDepartment() {
		return department;
	}

	public void setDepartment(BRDepartment department) {
		this.department = department;
	}
	
	
	
	
}
