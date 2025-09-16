public class Main {

	public static void main(String[] args){

		// Program 1; Hello world.

		System.out.println("Hello, World!");


		// Program 2; Compound interest

		float p = 15000.0f;
		float r = 0.055f;
		float t = 3.0f;	
		
		double final_amount = p * Math.pow((1 + r/1), t);	
		System.out.println(final_amount);


		// Program 3; Vowel or consonant

		String[] vowels = {"A", "E", "I", "O", "U"};

		String character = "a";
		character = character.toUpperCase();

		String result = " is not a vowel.";		

		for (int i = 0; i < 5; i++) {
			if (character.equals(vowels[i])){	
				result = " is a vowel.";
			}	
		}

		System.out.println(character + result);


		// Program 4; Find the largest number in a list

		int[] nums = {10, 20, 15};
		int max = 0;

		for (int i : nums) {
			max = (i > max) ? i : max;
		}
		System.out.println("The largest number in the array is: " + max);
	

		// Program 5; Leap year checker
		
		int year = 2015;

		String output = " is not a leap year.";

		if (year % 4 == 0){
			output = " is a leap year.";
		}
		
		System.out.println(year + output);


		// Program 6; Binary number adder

		int bnum1 = 0b1010;
		int bnum2 = 0b1101;

		System.out.println(Integer.toBinaryString(bnum1 + bnum2));
	}
}
