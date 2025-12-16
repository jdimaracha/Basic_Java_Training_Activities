package M3_Activity2;

import java.util.HashSet;
import java.util.Scanner;

public class Activity2_SetOps {
	public static void main(String[] args) {
		
		HashSet<String> products = new HashSet<>();
		products.add("Laptop");
		products.add("Mouse");
		products.add("Keyboard");
		products.add("Monitor");
		products.add("Printer");
		
		Scanner scan = new Scanner(System.in);
		String choice;
		
    	//System.out.println("");
		
        do {
        	System.out.println("1. Search a product");
            System.out.println("2. Add a product");
            System.out.println("3. Print all products and count");
            System.out.println("4. Exit");
            //System.out.print("Select an option: ");
            System.out.print("> ");
            choice = scan.nextLine().trim().toLowerCase();

            switch (choice) {
                case "1":
                    // Search a product
                    System.out.print("Enter product name to search: ");
                    String searchItem = scan.nextLine();
                    if (products.contains(searchItem)) {
                        System.out.println("Product found: " + searchItem);
                    } else {
                        System.out.println(searchItem + " is not found in the product list.");
                    }
                    System.out.println();
                    System.out.println("Select an option: ");
                    
                    break;

                case "2":
                    // Add a product
                    System.out.print("Enter product name to add: ");
                    String newProduct = scan.nextLine();
                    if (products.add(newProduct)) {
                        System.out.println(newProduct + " has been added.");
                    } else {
                        System.out.println(newProduct + " already exists in the product list.");
                    }
                    System.out.println();
                    System.out.println("Select an option: ");
                    
                    break;

                case "3":
                    // Print all products and count
                
                    System.out.println("All products:");
                    for (String product : products) {
                        System.out.println("- " + product);
                    }
                    System.out.println("Total unique products: " + products.size());
                    System.out.println();
                    System.out.println("Select an option: ");
                    
                    break;

                case "4":
                    // Exit
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid option. Reenter.");
            }
           
        } while (!choice.equals("4"));

        scan.close();
    }

}
