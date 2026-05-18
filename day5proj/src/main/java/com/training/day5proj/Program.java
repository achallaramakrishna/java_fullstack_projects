package com.training.day5proj;

import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the letter");
		char letter = scanner.next().charAt(0);
		
		switch(letter) {
		case 'A':
		case 'a':
		case 'E':
		case 'e':
		case 'I':
		case 'i':
		case 'O':
		case 'o':
		case 'U':
		case 'u':
			System.out.println("It is a vowel");
			break;
		default:
			System.out.println("It is a consonant");
			
				
		}
			

	}

}
