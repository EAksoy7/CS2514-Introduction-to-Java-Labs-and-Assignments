import java.util.Scanner;

public class Part2 {
	// A program to calculate the factorial of a number
	public static void main(String[] args){

		// Initialise variables
		Scanner scan = new Scanner(System.in);
		int num, i;
		long fact;

		System.out.println("Please enter an integer to find it's factorial");

		num = scan.nextInt();
		fact = num;

		for(i = 1; i < num; i++){
			fact *= i;
		}

		System.out.println(num + "! = " + fact);

	}
}
