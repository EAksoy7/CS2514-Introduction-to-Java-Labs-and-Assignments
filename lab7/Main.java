import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;

public class Main{
	
	static void part2(){
		Scanner scan = new Scanner(System.in);
		char input1, ouput2[];
		String input2 output1;

		System.out.println();
	}

	static void part2(){}


	static void part3(){
		Scanner scan = new Scanner(System.in);	
		String input;
		int[] letter_map = new int[26]; // Creating an array of 26 integers that will be used to count character appearances

		System.out.println("Please enter text input to check for duplicates: ");
		input = scan.nextLine();

		for(char letter : input.toCharArray()){
			if(Character.isLetter(letter)){
				letter = Character.toUpperCase(letter);
				int ascii_val = (int) letter - 65;
				letter_map[ascii_val]++;	
			}
		}

		for(int i = 0; i < 26; i++){
			if (letter_map[i] > 1){
				System.out.println("Duplicate letter found: " + Character.toString(i + 65) + ", Count: " + letter_map[i]);
			}
		}
	}

	static void part4(){
		Scanner scan = new Scanner(System.in);
		String input;
		Queue<Character>q = new LinkedList<>();
		Stack<Character> st = new Stack<Character>();

		System.out.println("Please enter a string to check if it is a palindrome: ");
		input = scan.nextLine();

		for(char letter : input.toCharArray()){
			letter = Character.toUpperCase(letter);
			q.add(letter);
			st.push(letter);
		}

		while(!q.isEmpty()){
			if(!(q.remove().equals(st.pop()))){
				System.out.println(input + " is not a palindrome.");
				return;
			}
		}
		System.out.println(input + " is a palindrome.");
	}

	public static void main(String[] args){
//		part3();
		part4();
	}
}
