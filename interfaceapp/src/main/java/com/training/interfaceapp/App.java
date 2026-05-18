package com.training.interfaceapp;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	int choice = 0;
    	System.out.println("Enter choice : ");
    	Scanner scanner = new Scanner(System.in);
    	choice = scanner.nextInt();
    	IFace iface = null;
    	
    	switch(choice) {
    		case 1:
    			iface = new Derived();
    			break;
    		case 2:
    			iface = new NewDerived();
    			break;
    	}
    	
    	iface.show(); // overriding happens, it calls derived show
        
        
        //Base b1 = new Base();
        //b1.show();
        
        //Derived d1 = new Derived();
        //d1.show();
          
        
        
        
        
    }
}
