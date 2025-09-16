import java.util.Scanner;

public class Part1 {
	// A program to find out if a number between 20-30 is a perfect number
	public static void main(String[] args){

		// Variables initialised	
		Scanner scan = new Scanner(System.in);
		int[] divisors = new int[30];
		divisors[0] = 1; // All integers can be divided by 1.
		int num, total = 0;

		// Get and check user input
		System.out.println("Please enter a number between 20 - 30");	
	
		num = scan.nextInt();
		
		if (num < 20 || num > 30) {
			System.out.println("Input must be between 20 and 30");
			return;
		}

		// Calculate and sum up all divisors
		for(int i = 1; i < num; i++){
			if (num % i == 0){ // If i is a divisor of the input, add it to the running total and print it
				total += i;
				System.out.printf(i + " ");
			}
		}
		System.out.printf("\n");

		// Output results
		if (total == num){
			System.out.println(num + " is a perfect number.");
		}
		else{
			System.out.println(num + " is not a perfect number.");
		}
	}	

}
