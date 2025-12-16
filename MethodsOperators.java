package M1_Activity3;

import java.util.Scanner;

public class MethodsOperators {
	
	public static void main (String[] args) {
		try (Scanner scan = new Scanner(System.in)) {
			// input integers
			System.out.print("Enter first integer: ");
			int num1 = scan.nextInt();
			
			System.out.print("Enter second integer: ");
			int num2 = scan.nextInt();
			
			// Compute sum, difference and product
			int sum = num1 + num2;
			int diff = num1 - num2;
			int prod = num1 * num2;
			
			// Display results
			System.out.println("Sum: " + sum);
			System.out.println("Difference: " + diff);
			System.out.println("Product: " + prod);
		}
	}

}
