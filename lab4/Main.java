import java.util.Scanner;
import java.util.Arrays;

public class Main {

	static Scanner scan = new Scanner(System.in);

	static void part1() {
		// A method to receive 10 user inputted integers and print how many odd and even numbers there are
		int odd = 0, even = 0, input;

		System.out.println("Please enter 10 numbers (press enter after each number)");

		for(int i = 0; i < 10; i++){
			input = scan.nextInt();
			if (input % 2 == 0){
				even += 1;
			}
			else {
				odd += 1;
			}
		}
	
		System.out.println(odd + " odd numbers, " + even + " even numbers.");
					
	}

	static void part2(float[] arr){
		// A method to calculate standard deviation
		float n = arr.length, mean = 0;
		double total = 0;

		for(int i = 0; i < n; i++){
			mean += arr[i];
		}	
		
		mean /= n;
		
		for(int i = 0; i < n; i++){
			total += Math.pow((arr[i] - mean), 2); // total += (xi - mean)^2
		}
		
		total /= n;
		total = Math.sqrt(total);
		System.out.println(total);
	}

	static void part3(){
		// A method to print 10 strings sorted alphabetically
		String[] names = new String[10];

		System.out.println("Please enter 10 names to be printed alphabetically. Please press enter after each name.");

		for(int i = 0; i < names.length; i++){
			names[i] = scan.nextLine();
		}

		Arrays.sort(names);

		System.out.println("\nSorted Alphabetically: \n");

		for(int i = 0; i < names.length; i++){
			System.out.println(names[i]);
		}
	}

	static void part4(){
		// Method to take dividend and divisor and print quotient and remainder. 
		int dividend, divisor;

		System.out.println("Please enter dividend: ");
		dividend = scan.nextInt();
		System.out.println("Please enter divisor: ");
		divisor = scan.nextInt();

		System.out.println("Quotient: " + dividend/divisor + "\nRemainder: " + dividend % divisor);
		
	}
	
	static void part5(){
		// Method to calculate power from user inputted base and exponent
		int base, exponent;

		System.out.println("Please enter base: ");
		base = scan.nextInt();
		System.out.println("Please enter exponent: ");
		exponent = scan.nextInt();

		System.out.println(base + "^" + exponent + " = " + Math.pow(base, exponent));
	}

	public static void main(String[] args){	
		//part1();
		//float[] arr = {1,2,3};
		//part2(arr);
		//part3();
		//part4();
		part5();
	}
}
