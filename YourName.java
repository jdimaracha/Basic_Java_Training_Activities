/**
 * 
 */
package ph.com.bpi.hello;

import java.util.Scanner;
/**
 * 
 */
public class YourName {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Age input
        System.out.print("Enter age: ");
        int age = input.nextInt();
        
        if (age < 18) {
        	System.out.println("Minor");
        } else if (age >= 18 && age <= 59) {
        	System.out.println("Adult");	
        } else if (age >= 60) {
        	System.out.println("Senior");
        
        }
    }
    
}
