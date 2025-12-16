package M1_Activity2;

import java.util.Scanner;

public class TypeCastingParsing {
	
	public static void main (String[] args) {
		Scanner scan = new Scanner(System.in);
		
		// Display 'What is your name?'
		System.out.print("Enter your age: ");
		String ageStr = scan.nextLine();
		
		// String to int
		int ageInt = Integer.parseInt(ageStr);
		System.out.println("Your age as int: " + ageInt);
		
		// int to double
		double ageDouble = (double) ageInt;
		System.out.println("Your age as double: " + ageDouble);
	}

}
