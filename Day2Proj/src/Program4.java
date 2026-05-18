
public class Program4 {
	
	public static boolean canVote(int age) {
		if(age >= 18) {
			return true;
		} else {
			return false;
		}
	}
	
	public static void main(String[] args) {
		
		int age = 17;
		
		if(canVote(age)) {
			System.out.println("you can vote");
		} else {
			System.out.println("you cannot vote");
		}
		
	}

}
