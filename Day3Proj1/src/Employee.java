
public class Employee {
	
	private int empId;
	
	private String firstName;
	
	private String lastName;
	
	// default constructor
	// constructor is a method
	// carries the same name of the class
	// gets called when an object is created.
	// doesnt have any return type
	public Employee() {
		System.out.println("Constructor called");
	}
	
	// setters and getters
	// this is the current object
	// function
	// method | member function
	// they belong to a class.
	
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public int getEmpId() {
		return this.empId;
	}
	
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	
	public String getFirstName() {
		return this.firstName;
	}
	
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	public String getLastName() {
		return this.lastName;
	}
	
	
	
	
	
	
	
	
	
	

}
