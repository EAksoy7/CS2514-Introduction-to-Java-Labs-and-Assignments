import java.util.Scanner;

public class Main{

	static void part1(){
		Scanner scan = new Scanner(System.in);
		int counter = 0;
		String input_str;
		char input_char;

		System.out.println("Please enter the string to check: ");
		input_str = scan.nextLine();
		System.out.println("Please enter the character to check for: ");
		input_char = Character.toUpperCase(scan.next().charAt(0));


		for (int i = 0; i < input_str.length(); i++){
			if (input_str.toUpperCase().charAt(i) == input_char){
				counter++;
			}
		}

		System.out.println("Number of occurrences of " + input_char + " in input string: " + counter);
	}

	static void part2(){
		Scanner scan = new Scanner(System.in);
		String input;

		System.out.println("Please enter string to have whitespace removed: ");
		input = scan.nextLine();
		input = input.replaceAll("\\s", "");
		System.out.println(input);
	}

	static voi    static void part1() {}
d part3(){
		Scanner scan = new Scanner(System.in);
		int[] count1 = new int[26];
		int[] count2 = new int[26];
		String input1, input2;

		System.out.println("Anagram Checker");
		System.out.println("Please enter first word:");
		input1 = scan.nextLine();
		System.out.println("Please enter second word:");
		input2 = scan.nextLine();

		if(input1.length() != input2.length()){
			System.out.println("The inputs are not anagrams of each other.");
			return;
		}

		for(int i = 0; i < input1.length(); i++){
			// Getting character at i and converting to uppercase
			// Then, cast to int to get the ASCII value, then subtract 65 to get the characters position in the alphabet
			int char1 = ((int) input1.toUpperCase().charAt(i)) - 65; 
			int char2 = ((int) input2.toUpperCase().charAt(i)) - 65;

			// Iterating the counts for each character
			count1[char1]++;
			count2[char2]++;	
		}

		for(int i = 0; i < input1.length(); i++){
			if(count1[i] != count2[i]){
				System.out.println("The inputs are not anagrams of each other.");
				return;
			}	
		}

		System.out.println("The inputs are anagrams of each other.");

	}

	static void part4(){
		Scanner scan = new Scanner(System.in);
		String input_str, temp = "";
		String[] output_arr;
		char[] char_array;
		int splitting_input, splitting_num, i = 1, j = 0;

		System.out.println("Please enter string to be split: ");
		input_str = scan.nextLine();
		System.out.println("Please enter the number of parts the string should be split into: ");
		splitting_input = scan.nextInt();
		output_arr = new String[splitting_input]; // Making empty cells for the split string
		char_array = input_str.toCharArray();


		if (splitting_input > input_str.length()){
			System.out.println("Splitting number can't be greater than the length of the string");
			return;
		}
		if (input_str.length() % splitting_input != 0){
			System.out.println("The input string cannot be divided into " + splitting_input + " equal parts.");
			System.out.println("Adding " + input_str.length() % splitting_input + " spaces will make up for the difference");
			return;
		}

		splitting_num = input_str.length() / splitting_input;

		for(i = 0; i < char_array.length; i++) {
			temp += char_array[i];

			if (i > 0 && i % splitting_num == 0 || i == char_array.length - 1) {
				output_arr[j] = temp;
				temp = "";
				j++;
			}
		}

		for(i = 0; i < output_arr.length; i++){
			System.out.println(output_arr[i]);
		}
	}

	public static void main(String[] args){
//		part1();
//		part2();
//		part3();
		part4();
	}
}
