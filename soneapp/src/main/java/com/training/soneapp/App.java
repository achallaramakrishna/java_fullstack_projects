	package com.training.soneapp;
	
	
	import org.springframework.core.io.Resource;
	
	import com.training.model.Employee;
	import com.training.model.Student;
	
	import org.springframework.beans.factory.xml.XmlBeanFactory;
	import org.springframework.core.io.ClassPathResource;
	import org.springframework.beans.factory.BeanFactory;
	
	public class App 
	{
	    public static void main( String[] args )
	    {
	    	   Resource resource = new ClassPathResource("applicationContext.xml");
	           
	           BeanFactory factory = new XmlBeanFactory(resource);  // container gets created //
	          // all the objects mentioned are created.
	           // employee and student object get created
	           // references are available to pickup
	           
	           Employee e1 = (Employee) factory.getBean("employee");
	           System.out.println(e1);
	           
	           e1.setEmpId(100);
	           e1.setName("ashok");
	           System.out.println(e1);
	           
	           Employee e2 = (Employee) factory.getBean("employee");
	           
	           System.out.println(e2);
	           
	           Employee emp1 = (Employee) factory.getBean("e1");
	           emp1.setEmpId(200);
	           emp1.setName("ayappa");
	           System.out.println(emp1);
	           System.out.println("e2");
	           System.out.println(e2);
	           Student student = (Student) factory.getBean("student");
	           
	           System.out.println(student);
	           
	           
	           Student st1 = (Student) factory.getBean("mystudent");
	           
	           System.out.println(st1);
	           
	           Employee myemp= (Employee) factory.getBean("myemp");
	           
	           System.out.println(myemp);
	        		   
	        		   
	    }
	}
