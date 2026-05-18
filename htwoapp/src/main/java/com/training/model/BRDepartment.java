package com.training.model;

import java.util.List;

import javax.persistence.*;

@Entity
@Table(name="departments")
public class BRDepartment {
	
	@Id
	@Column(name="dept_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int deptId;
	
	@Column(name="dept_name")
	private String deptName;
	
	
	@OneToMany(mappedBy="department")
	private List<BREmployee> employees;
	
	
	
	public List<BREmployee> getEmployees() {
		return employees;
	}

	public void setEmployees(List<BREmployee> employees) {
		this.employees = employees;
	}

	public BRDepartment() {
		
	}

	public BRDepartment(String string) {
		
		this.deptName = string;
	}

	public int getDeptId() {
		return deptId;
	}

	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	@Override
	public String toString() {
		return "BRDepartment [deptId=" + deptId + ", deptName=" + deptName + "]";
	}
	
	

}
