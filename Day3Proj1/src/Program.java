
public class Program {

	public static void main(String[] args) {
		
		Employee e3 = new Employee();
		
		// created an instance.
		// new - to create an instance.
		// Employee *pe = new Employee();
		// java, every object variable
		// reference by itself.
		Employee employee = new Employee();
		Employee employee1 = new Employee();
		
		employee.setEmpId(100);
		employee.setFirstName("Rama");
		employee.setLastName("Achalla");
		
		System.out.println(employee.getEmpId());
		System.out.println(employee.getFirstName());
		System.out.println(employee.getLastName());
	
		employee1.setEmpId(101);
		employee1.setFirstName("Harish");
		employee1.setLastName("Kumar");
		
		System.out.println(employee1.getEmpId());
		System.out.println(employee1.getFirstName());
		System.out.println(employee1.getLastName());
		
		employee = null;
		e3 = null;
		employee1 = null;
		
	}

}
