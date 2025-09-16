import java.util.Scanner;

public class Main{

	public static void main(String[] args){


		// --- ASSIGNMENT PART 1 ---
		System.out.println("--- ASSIGNMENT PART 1 ---");
		int year = 2015; // Choosing 2015 as the year to determine
		  
		String output = " is not a leap year."; // Output defaults to not a leap year

		// If a year is not a century year (divisible by 100) and divisible by 4, 
		// OR if it's a century year and divisible by 400, then it is a leap year
		if ((year % 100 != 0 && year % 4 == 0) || (year % 100 == 0 && year % 400 == 0)){
			output = " is a leap year.";
		}

		// Print the output
		System.out.println(year + output);


		// --- ASSIGNMENT PART 2 ---
		System.out.println("\n--- ASSIGNMENT PART 2 ---");
		int bnum1 = 0b1010; // Creating the two numbers to be added
                int bnum2 = 0b1101;

		// the Integer.toBinaryString function adds the two numbers in binary and casts them to a string
                System.out.println(Integer.toBinaryString(bnum1 + bnum2));



		// --- ASSIGNMENT PART 3 ---
		System.out.println("\n--- ASSIGNMENT PART 3 ---");
                int i;
                String stars = "*", spaces = "    "; // Four spaces in the spaces variable

                System.out.println(); // newline

                for (i = 0; i < 5; i++){
                        System.out.println(spaces + stars);
                        stars = stars.concat("*"); // Adding an extra star to the stars string
                        if (spaces.length() > 0){
                                spaces = spaces.substring(0, spaces.length() - 1); // If spaces is longer than 0, remove a space
                        }
                }


		// --- ASSIGNMENT PART 4 ---
		System.out.println("\n--- ASSIGNMENT PART 4 ---");
                System.out.println("Please enter the size of diamond you would like to print:");
	
                Scanner scan = new Scanner(System.in);	// Creating a new scanner object called scan
                int input = scan.nextInt();
                stars = "*"; // Reusing the stars and spaces variables from Part 3
                spaces = " ";
                spaces = spaces.repeat(input / 2);

                for(i = 0; i < input; i++){

                        System.out.println(spaces + stars);

                        if (i < (input / 2)){ 			// For the first half of the diamond
                                stars = stars.concat("**");
                                if (spaces.length() > 0){
                                        spaces = spaces.substring(0, spaces.length() - 1);
                                }
                        }
                        else{					// For the second half of the diamond
                                spaces = spaces.concat(" ");
                                if (stars.length() > 1){
                                        stars = stars.substring(0, stars.length() - 2);
                                }
                        }
                }
	}
}
