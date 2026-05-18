package com.training.interfaceapp;

public class InkjetPrinter implements Printer {

	@Override
	public void print() {
		System.out.println("Printing via ink matrix printer");
		
	}

}
