package M1_Activity4;

import java.util.Scanner;

public class ConditionalStatements {
	public static void main (String [] args) {
		try (Scanner scan = new Scanner(System.in)) {
			System.out.print("Enter your age: ");
			int age = scan.nextInt();
			
			if ( age >= 0 && age < 18 ) {
				System.out.println("Minor");
			} else if (age >= 18 && age <= 59) {
				System.out.println("Adult");
			} else if (age >= 60) {
				System.out.println("Senior");
			} else if (age < 0) {
				System.out.println("Invalid age");
			}
		}
		
	}

}
