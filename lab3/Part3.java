import java.util.Scanner;

public class Part3 {
	// A program to print various silly little asterisks

	public static void main(String[] args){

		Scanner scan = new Scanner(System.in);
		int i, input;
		String stars = "*", spaces = "    "; // Four spaces in the spaces variable

		for(i = 0; i < 5; i++){
			System.out.println(stars);
			stars = stars.concat("*");
		}

		stars = "*";

		System.out.println(); // newline

		for (i = 0; i < 5; i++){
			System.out.println(spaces + stars);
			stars = stars.concat("*");
			if (spaces.length() > 0){
				spaces = spaces.substring(0, spaces.length() - 1);
			}
		}

		// Print diamond of user determined size
		System.out.println("Please enter the size of diamond you would like to print:");
	
		input = scan.nextInt();
		stars = "*";
		spaces = " ";
		spaces = spaces.repeat(input / 2);

		for(i = 0; i < input; i++){

			System.out.println(spaces + stars);
			
			if (i < (input / 2)){
				stars = stars.concat("**");
				if (spaces.length() > 0){
					spaces = spaces.substring(0, spaces.length() - 1);
				}
			}
			else{
				spaces = spaces.concat(" ");
				if (stars.length() > 1){
					stars = stars.substring(0, stars.length() - 2);
				}	
			}	
		}
	}
}
