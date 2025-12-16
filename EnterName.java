package M1_Activity1;

import java.util.Scanner;

public class EnterName {
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		// Display 'What is your name?'
		System.out.print("What is your name? ");
		String name = scan.nextLine();
		
		System.out.println("Hello " + name + "!");
	}

}
