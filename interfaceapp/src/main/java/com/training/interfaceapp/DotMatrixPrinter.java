package com.training.interfaceapp;

// HDFCPaymentGateway implements PaymentGateway
public class DotMatrixPrinter implements Printer {

	@Override
	public void print() {
		System.out.println("Printing via dot matrix printer");
		
	}
	
	//public void makePayment() {
	//	System.out.println("payment via hdfc payment gateway");
	//}

}
