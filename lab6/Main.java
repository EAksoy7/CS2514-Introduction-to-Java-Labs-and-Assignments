import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Collections;
import java.util.Scanner;

public class Main {

	static Scanner scan = new Scanner(System.in);

	static void part1(){
	
		ArrayList<String> modules = new ArrayList<String>();
		modules.add("Cryptography");
		modules.add("Databases");
		modules.add("OS");
		modules.add("Networking");

		for(int i = 0; i < modules.size(); i++){
			if(modules.get(i) == "Networking"){
				modules.remove(i);
			}
		}	

		Collections.sort(modules, Collections.reverseOrder());

		for(int i = 0; i < modules.size(); i++){
			System.out.println(modules.get(i));
		}
	}

	// Skipping part 2, question description too ambiguous.

	static void part3(){
		class LinkedListasdf {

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
				node.next = new_node;	// Setting the node at index i - 1 to have the new node as it's next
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

		LinkedListasdf ll = new LinkedListasdf();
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

	static void part4(){
		LinkedList<Integer> ll1 = new LinkedList<Integer>();
		ArrayList<Integer> ll2 = new ArrayList<Integer>();

		ll1.addLast(11);
		ll1.addLast(22);
		ll1.addLast(6);
		ll1.addLast(89);
		ll1.addLast(99);

		ll1.forEach( (n) -> {ll2.add(n);} );

		System.out.println(ll1);
		System.out.println(ll2);
	}

	public static void main(String[] args){
		//part1();
		//part3();
		part4();
	}
}
