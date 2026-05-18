import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		
		int num = 0;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number : ");
		num = scanner.nextInt();
		//a) double it.
		System.out.println("Double - " + num * 2);
		
		//b) half it.
		System.out.println("Half - " + num / 2);
		
		//c) square it.
		
		System.out.println("Square - " +  num * num);
		
		//d) multiply 5.
		
		System.out.println("Multiply by 5 - " +  num * 5);

		//e) divide by 5.
		
		System.out.println("Divide by 5 - " +  num / 5);

		//g) subtract by 13.
		
		System.out.println(num - 13);

		System.out.println("Welcome to Java");
	}

}
