package M3_Activity3;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Activity3_MapOps {
	public static void main(String[] args) {
		Map<String, Integer> products = new LinkedHashMap<>();
		products.put("Laptop", 40000);
		products.put("Mouse",500);
		products.put("Keyboard",1500);
		products.put("Monitor",5000);
		products.put("Printer",7500);
		
		Scanner scan = new Scanner(System.in);
		String choice;
		
        do {
        	System.out.println();
        	System.out.println("Select an option: ");
        	System.out.println("1. Search a product");
            System.out.println("2. Add a product");
            System.out.println("3. Print all products and count");
            System.out.println("4. Find the cheapest product");
            System.out.println("5. Exit");
            //System.out.print("Select an option: ");
            System.out.print("> ");
            //choice = scan.nextLine().trim().toLowerCase();
            choice = scan.nextLine();

            switch (choice) {
                case "1":
                    // Search a product
                    System.out.print("Enter product name to search: ");
                    String searchItem = scan.nextLine();
                    if (products.containsKey(searchItem)) {
                        System.out.println("Product found: Price: " + products.get(searchItem));
                    } else {
                        System.out.println("Product not found!");
                    }

                    break;
                    
                case "2":
                    // Add a product
                    System.out.print("Enter product name to add: ");
                    String newProduct = scan.nextLine();

                    System.out.print("Enter price: ");
                    String prc = scan.nextLine();
                    Integer price = Integer.parseInt(prc);
                   
                                        
                    products.put(newProduct, price);
                    System.out.println("Product added: " + newProduct);
                   
                    break;

                case "3":
                    // Print all products and count
                
                    System.out.println("All products:");
                    for (Map.Entry<String, Integer> entry : products.entrySet()) {
                        System.out.println(entry.getKey() + ": " + entry.getValue());
                    }
                    System.out.println("Total unique products: " + products.size());
                    
                    break;
                case "4":
                	// Find the cheapest product
                	String cheapestProduct = null;
                	int cheapestPrice = Integer.MAX_VALUE;
                	
                	for (Map.Entry<String, Integer> entry : products.entrySet()) {
                		if (entry.getValue() < cheapestPrice ) {
                			cheapestPrice = entry.getValue();
                			cheapestProduct = entry.getKey();
                		}
                	}
                	
            		System.out.println("Cheapest Product: " + cheapestProduct + " - " + cheapestPrice);
            			            		
                	break;
                	
                case "5":
                    // Exit
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid option. Reenter.");
            }
           
        } while (!choice.equals("5"));

        scan.close();
        
	}

}
