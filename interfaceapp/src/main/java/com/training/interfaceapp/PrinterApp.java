package com.training.interfaceapp;

import java.util.Scanner;

public class PrinterApp {

	public static void main(String[] args) {
		int choice = 0;
		Printer printer = null;
		WordApp app = new WordApp();
		while(true) {
			System.out.println("1. Dot Matrix Printer ");
			System.out.println("2. Inkjet Printer ");
			System.out.println("3. Laser Printer ");
			System.out.println("4. Exit. ");
		
			System.out.println("Enter choice : ");
	    	Scanner scanner = new Scanner(System.in);
	    	choice = scanner.nextInt();
	    	
	    	
	    	switch(choice) {
	    		case 1:
	    			printer = new DotMatrixPrinter();
	    			break;
	    		case 2:
	    			printer = new InkjetPrinter();
	    			break;
	    		case 3:
	    			printer = new LaserPrinter();
	    			break;
	    		case 4:
	    			System.exit(0);
	    	}
	    	
	    	
	    	app.doPrinting(printer);

		}
    	
	}

}
