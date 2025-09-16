import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;

public class Main{
	
	static void part1(){
		Scanner scan = new Scanner(System.in);
		char input1;
        char[] output2;
        String input2, output1;

        System.out.println("Please enter char to be converted to string: ");
        input1 = scan.next().charAt(0);
        output1 = String.valueOf(input1);

        System.out.println("Char input: " + input1 + "\nString output: " + output1);

        System.out.println("Please enter a string to be converted to char: ");
        input2 = scan.nextLine();
		input2 = scan.nextLine(); // The scan.next() above does not read a newline, therefore 2 nextLine scans are needed to correctly read the next input
        output2 = input2.toCharArray();

        System.out.println("String input: " + input2 + "\nCharacter array output: ");
        for (char character : output2){
            System.out.print(character + " ");
        }
        System.out.print("\n");
	}

	static void part2(){
		Scanner scan = new Scanner(System.in);
		String input, output = "";
		String[] splitted;
		int i;

		System.out.println("Please enter string to be reversed: ");
		input = scan.nextLine();
		splitted = input.split(" ");

		i = splitted.length - 1;
		while(i >= 0){
			output = output + splitted[i] + " ";
			i--;
		}

		System.out.println("Reversed string: " + output);
	}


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
//      part1();
		part2();
//		part3();
//      part4();

	}
}
