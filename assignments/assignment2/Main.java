import java.util.Scanner;
import java.util.Arrays;

public class Main{
	public static void main(String[] args){

	Scanner scan = new Scanner(System.in);
     
        // --- ASSIGNMENT PART 1 ---
	System.out.println("ASSIGNMENT PART 1");
        String[] names = new String[10]; // This will store the names

        System.out.println("Please enter 10 names to be printed alphabetically. Please press enter after each name.");

        for(int i = 0; i < names.length; i++){
                names[i] = scan.nextLine();	// Getting names from user
        }

        Arrays.sort(names);			// Using the built in sort function on the names array

        System.out.println("\nSorted Alphabetically: \n");

        for(int i = 0; i < names.length; i++){
                System.out.println(names[i]);	// Printing the sorted array
        }
        
	// --- ASSIGNMENT PART 2 ---
	System.out.println("\nASSIGNMENT PART 2");
	int dividend, divisor;			// Declaring divider and dividend variables

	System.out.println("Please enter dividend: ");
	dividend = scan.nextInt();		// Getting dividend from user
	System.out.println("Please enter divisor: ");
	divisor = scan.nextInt();		// Getting divider from user

	// Calculating dividend / divider and dividend % divider and printing
	System.out.println("Quotient: " + dividend/divisor + "\nRemainder: " + dividend % divisor); 

	// --- ASSIGNMENT PART 3 ---
	System.out.println("\nASSIGNMENT PART 3");
	int base, exponent; 	// declaring base and exponent variables

	System.out.println("Please enter base: ");
	base = scan.nextInt();	// Getting base from user
	System.out.println("Please enter exponent: ");
	exponent = scan.nextInt();	// Getting exponent from user

	System.out.println(base + "^" + exponent + " = " + Math.pow(base, exponent)); // using Math.pow to calculate base^exponent
        

	// --- ASSIGNMENT PART 4 --- 
	System.out.println("\nASSIGNMENT PART 4");	

	int[][] mat1 = {{0,0,0},{0,0,0},{0,0,0}}, mat2 = {{0,0,0},{0,0,0},{0,0,0}}; // Declaring empty matrices

	
	System.out.println("Please enter values for first matrix (seperated by newline)");
	for(int i = 0; i < 3; i++){
		System.out.println("Row " + i);
		for(int j = 0; j < 3; j++){
			mat1[i][j] = scan.nextInt();	// Getting input from user for mat1	
		}
	}

	System.out.println("Please enter values for second matrix (seperated by newline)");
	for(int i = 0; i < 3; i++){
		System.out.println("Row " + i);
		for(int j = 0; j < 3; j++){
			mat2[i][j] = scan.nextInt();	// Getting input from user for mat2	
		}
	}

	// Initialize variables
	int[][] ret_mat = {{0,0,0},{0,0,0},{0,0,0}}; 	// Declaring result array
	int i, j;

	for(i = 0; i < ret_mat.length; i++){
		for(j = 0; j < ret_mat[0].length; j++){
			ret_mat[i][j] = mat1[i][j] + mat2[i][j]; // Adding values from mat1 and mat2 and assigning them to results
		}
	}

	for(i = 0; i < 3; i++){
		System.out.println(ret_mat[i][0] + " " + ret_mat[i][1] + " " + ret_mat[i][2]); // Printing each row of results
	}

	}
}
