import java.util.Scanner;

public class Program2 {
	
	public static double getArea(int radius) {
		return Math.PI * radius * radius;
	}
	
	public static double getPerimeter(int radius) {
		return 2 * Math.PI * radius;
	}
	
	public static void main(String[] args) {
		
		int radius = 0;
		double area = 0.0;
		double perimeter = 0.0;
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the radius : ");
		radius = scanner.nextInt();
		
		area = getArea(radius);
		
		perimeter = getPerimeter(radius);
		
		System.out.println("Area - " + area);
		System.out.println("Perimeter - " + perimeter);
	}

}
