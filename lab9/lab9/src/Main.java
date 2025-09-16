import java.util.Scanner;

public class Main {

    static void part1() {
        // Function to find and print all subsets of a string
        Scanner scan = new Scanner(System.in);
        String input;
        int i, j;

        System.out.println("Please enter string to find all possible substrings: ");
        input = scan.nextLine();

        for (i = 0; i < input.length(); i++){
            for(j = i; j < input.length(); j++){
                System.out.println((input.substring(i, j+1)));
            }
        }

    }

    static void part2() {
        Scanner scan = new Scanner(System.in);
        String input, longest = "", substring = "";
        int[] letters = new int[26];
        int i = 0, character;

        System.out.println("Please enter a string to find it's longest repeating substring: ");
        input = scan.nextLine();

        while(i < input.length()){
            // Get the character at i, convert to uppercase, then subtract 65 to get it's position in the alphabet
            character = Character.toUpperCase(input.charAt(i)) - 65;

            if (character == -33){ // If the character is a space
                i++;
                substring += " ";
                continue;
            }

            if(letters[character] == 0){
                letters[character]++;
                substring += input.charAt(i);
            }
            else {
                letters = new int[26];

                if (substring.length() > longest.length()){
                    longest = substring;
                }

                substring = "";
            }

            i++;
        }
        // If the longest was never changed that means there was no repetition in the string, therefore the string is the longest substring with no repetition
        if (longest.isEmpty()){
            longest = substring;
        }

        System.out.println("The longest substring with no repeating characters in " + input + " is: " + longest);

    }

    static void part3() {
        Scanner scan = new Scanner(System.in);
        String input, substring = "", longest = "";

        System.out.println("Please enter string to find longest repeating sequence: ");
        input = scan.nextLine();

        for(char character : input.toCharArray()){
            if(substring.isEmpty() || character == substring.charAt(substring.length() - 1)){
                substring += character;
            }
            else{
                if(longest.length() < substring.length()){
                    longest = substring;
                }
                substring = "";
            }
        }
        if(longest.isEmpty()){ // If the longest was never changed that means there was only repetition in the string, therefore the longest repeating substring is the string
            longest = substring;
        }
        System.out.println("The longest substring with just repeating characters in " + input + " is: " + longest);

    }

    public static void main(String[] args) {
        //part1();
        //part2();
        part3();
    }
}