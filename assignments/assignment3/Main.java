import java.util.Scanner;
import java.util.Queue;
import java.util.Stack;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedList;

public class Main{

	static int[] part1(int[][][] mat1, int n){	
		// mat1 is the 3D matrix, n is the number to search for
		int i, j, k; // These will be used for loops

		// Printing the input matrix line by line in each "slice"
		for (i = 0; i < mat1.length; i++){
			System.out.println("Layer "+ (i + 1));
			for (j = 0; j < mat1[0].length; j++){
				System.out.println(Arrays.toString(mat1[i][j]));
			}
		}
		
		// Searching for the desired value, the matrix is unsorted so the only option is linear search
		for(i = 0; i < mat1.length; i++){
			for(j = 0; j < mat1[0].length; j++){
				for(k = 0; k < mat1[0][0].length; k++){
					if(mat1[i][j][k] == n){
						int[] coordinates = {i, j, k};
						return coordinates;
					}
				}
			}
		}
		return null;	
	}

	static void part2(){
			class LinkedListCustom{

				// Creating the node class
				static class Node{
					int data;
					Node next;

					// Constructor
					Node(int d){
						data = d;
						next = null;
					}
				}

				// LinkedList variables declared
				Node head, last; 
				int size = 0;

				public void insert(int data){

					Node new_node = new Node(data);

					if(head == null){
						head = new_node;
						last = head;
					}
					else{
						last.next = new_node;
						last = new_node;
					}

					size++;
				}

				public void insert_index(int data, int index){
					if(index + 1 > size){
						System.out.println("Index out of range");
					}

					Node new_node = new Node(data);
					int i = 0;
					Node node = head;
					Node new_next;

					while(i < index - 1){
						node = node.next;
						i++;
					}
					new_next = node.next;
					node.next = new_node;   // Setting the node at index i - 1 to have the new node as it's next
					new_node.next = new_next; // Setting new_node's next as the old next of node i - 1
				}

				public Node pop(){
					Node node = head;
					Node del_node = last;

					while(node.next != last){
						node = node.next;
					}
					node.next = null;
					last = node;
					size--;
					return del_node;
				}

				public Node pop(int index){
					if(Math.abs(index) > size - 1){
						System.out.println("Index out of range");
					}
					if(index < 0){
						index = size - 1 - index;
					}
					int i = 0;
					Node node = head;
					Node del_node;

					if(index == 0){
						del_node = head;
						head = del_node.next;
						del_node.next = null;
						size--;
						return del_node;
					}
					else{
						while(i++ < index - 1){
							node = node.next;
						}

						del_node = node.next;
						node.next = del_node.next;

						if(node.next == null){
							last = node;
						}

						size--;
						return del_node;
					}


				}

				public void printLL(){
					System.out.print("<");
					Node current = head;
					while(current != last){
						System.out.print(current.data + ",");
						current = current.next;
					}
					System.out.print(last.data + ">\n");
				}
			}

			LinkedListCustom ll = new LinkedListCustom();
			ll.insert(11);
			ll.insert(22);
			ll.insert(6);
			ll.insert(89);
			ll.insert(99);
			ll.insert_index(50, 2);
			ll.printLL();
			ll.pop(1);
			ll.pop(0);
			ll.pop();
			ll.printLL();

		}

	static void part3(){
		//--- ASSIGNMENT PART 3 ---
                Scanner scan = new Scanner(System.in);
                String input;
                int[] letter_map = new int[26]; // Creating an array of 26 integers that will be used to count character appearances

                System.out.println("Please enter text input to check for duplicates: ");
                input = scan.nextLine();

                for(char letter : input.toCharArray()){
			// Checks each character to see if it is a letter, then converts to uppercase and increments its counter
                        if(Character.isLetter(letter)){
                                letter = Character.toUpperCase(letter);
                                int ascii_val = (int) letter - 65;
                                letter_map[ascii_val]++;
                        }
                }

                for(int i = 0; i < 26; i++){
                        if (letter_map[i] > 1){
				// If there is more than one appearance of a letter, print a message saying so
                                System.out.println("Duplicate letter found: " + Character.toString(i + 65) + ", Count: " + letter_map[i]);
                        }
                }
        }

        static void part4(){
		// --- ASSIGNMENT PART 4 --- 
		Scanner scan = new Scanner(System.in);
                String input;
                Queue<Character>q = new LinkedList<>();
                Stack<Character> st = new Stack<Character>();

                System.out.println("Please enter a string to check if it is a palindrome: ");
                input = scan.nextLine();

                for(char letter : input.toCharArray()){
			// Converts each letter to uppercase and adds it to the queue and stack
                        letter = Character.toUpperCase(letter);
                        q.add(letter);
                        st.push(letter);
                }

                while(!q.isEmpty()){
			// iterates forwards over the queue and backwards over the stack, checking for equality
                        if(!(q.remove().equals(st.pop()))){
                                System.out.println(input + " is not a palindrome.");
                                return;
                        }
                }
                System.out.println(input + " is a palindrome.");
        }

	static void part5(){
		// --- ASSIGNMENT PART 5 ---
                Scanner scan = new Scanner(System.in);
                int[] count1 = new int[26]; // Creating two arrays to be used to keep a counter for each letter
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


        static void part6(){
		// --- ASSIGNMENT PART 6 ---
		class Customer{
			String name, memberType;
			boolean member = false;

			// Constructor
			public Customer(String name){
				this.name = name;
			}

			// String method
			public String toString(){
				String ret_str = "Name: " + name + "\nMembership: " + member;

				if(member){ 
					ret_str = ret_str + "\nMembership Type: " + memberType;
				}

				return ret_str;

			}

			public String getName(){
				return name;
			}

			public boolean isMember(){
				return member;
			}

			public String getMemberType(){
			// If the user isn't a member, return an empty string, otherwise return their membership type
				if (member){
					return memberType;
				}
				return "";
			}

			public void setMember(boolean newMember){
				this.member = newMember;
			}

			public void setMemberType(String newType){
				// If the user isn't already a member, make them one, then assign the new member type to them
				if(member){
					this.memberType = newType;
				}
				else{
					this.setMember(true);
					this.memberType = newType;
				}
			}
		}

		class Visit{
			Customer customer;
			Date date;
			double serviceExpense, productExpense;

			public Visit(Customer customer, Date date){
				this.customer = customer;
				this.date = date;
			}

			public String getName(){
				return customer.getName();
			}

			public double getServiceExpense(){
				// 1. Get membership type
				// 2. Get appropriate discount for that membership type
				// 3. Apply the discount
				String membershipType = customer.getMemberType();
				double discount = DiscountRate.getServiceDiscountRate(membershipType); 
				return serviceExpense - (serviceExpense * discount);
			}

			public double getProductExpense(){
				// 1. Get membership type
				// 2. Get appropriate discount for that membership type
				// 3. Apply the discount
				String membershipType = customer.getMemberType();
				double discount = DiscountRate.getProductDiscountRate(membershipType);
				return productExpense - (productExpense * discount);
			}

			public double getTotalExpense(){
				return this.getServiceExpense() + this.getProductExpense();
			}

			public void setServiceExpense(double ex){
				this.serviceExpense = ex;
			}

			public void setProductExpense(double ex){
				this.productExpense = ex;
			}

			public String toString(){
				// returns a string containing the name, date and expenses with discounts applied
				String ret_str = "Name: " + this.getName() + "\nDate: " + date + "\nService Expense: " + serviceExpense + "\nProduct Expense: " + productExpense + "\nTotal Expense: " + this.getTotalExpense(); 
				return ret_str;
			}


			public static class DiscountRate {
				static double serviceDiscountPremium = 0.2;
				static double serviceDiscountGold = 0.15;
				static double serviceDiscountSilver = 0.1;
				static double productDiscountPremium  = 0.1;
				static double productDiscountGold  = 0.1;
				static double productDiscountSilver  = 0.1;

				public static double getServiceDiscountRate(String type){

					double discount = 0;

					if(type.equals("Premium")){
						discount = serviceDiscountPremium;
					}
					else if(type.equals("Gold")){
						discount = serviceDiscountGold;
					}
					else if(type.equals("Silver")){
						discount = serviceDiscountSilver;
					}

					return discount;
				}

				public static double getProductDiscountRate(String type){

					double discount = 0;

					if(type.equals("Premium")){
						discount = productDiscountPremium;
					}
					else if(type.equals("Gold")){
						discount = productDiscountGold;
					}
					else if(type.equals("Silver")){
						discount = productDiscountSilver;
					}

					return discount;
				}
			}
		}

		// Testing the classes

		// Creating our customer
		Customer Dave = new Customer("Dave");
		System.out.println(Dave);
		System.out.println(Dave.isMember());

		// Customer makes a visit to the salon without any membership
		System.out.println("\nDave is visiting the salon:\n");
		Visit visit1 = new Visit(Dave, new Date());
		visit1.setServiceExpense(25.0);
		visit1.setProductExpense(10.0);
		System.out.println(visit1);

		// Customer gets a gold membership
		System.out.println("\nUpdating membership\n");
		Dave.setMember(true);
		Dave.setMemberType("Gold");
		System.out.println(Dave);
		System.out.println(Dave.isMember() + " " + Dave.getMemberType());

		// Customer makes a second visit, getting the same thing but now with a membership
		System.out.println("\nDave is visiting the salon with his new membership, he's getting the same thing:\n");
		Visit visit2 = new Visit(Dave, new Date());
		visit1.setServiceExpense(25.0);
		visit1.setProductExpense(10.0);
		System.out.println(visit1);
	}
	
	public static void main(String[] args){
		System.out.println("ASSIGNMENT PART 1");
		int[][][] matrix = {{{1,2,3},{4,5,6},{7,8,9}},{{11,12,13},{14,15,16},{17,18,19}},{{21,22,23},{24,25,26},{27,28,29}}};
		int[] coords = part1(matrix, 12);
		System.out.println(Arrays.toString(coords));
		
		System.out.println("\nASSIGNMENT PART 2");
		part2();

		System.out.println("\nASSIGNMENT PART 3");
		part3();

		System.out.println("\nASSIGNMENT PART 4");
		part4();

		System.out.println("\nASSIGNMENT PART 5");
		part5();

		System.out.println("\nASSIGNMENT PART 6");
		part6();	
	}
}
