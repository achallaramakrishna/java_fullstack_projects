
public class Program5 {

	public static void main(String[] args) {
		
		char color = 'r';
		
		
		/*
		 * if (color == 'r') { System.out.println("Color is red"); } else if (color ==
		 * 'b') { System.out.println("Color is blue"); } else if (color == 'g') {
		 * System.out.println("Color is green"); } else {
		 * System.out.println("Any other color"); }
		 */
		 

		switch(color) {
		
		case 'r':
			System.out.println("Color is red");
			break;
		case 'b':
			System.out.println("Color is blue");
			break;
		case 'g':
			System.out.println("Color is green");
			break;
		default:
			System.out.println("Any other color");
		}
	}

}
