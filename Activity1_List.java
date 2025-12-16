package M3_Activity1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Activity1_List {
	public static void main(String[] args) {
		ArrayList<String> product = new ArrayList<>();
		
		//Add products
		product.add("Laptop");
		product.add("Mouse");
		product.add("Keyboard");
		product.add("Monitor");
		product.add("Printer");
		
		//Display products
		System.out.println("All products:");
		for (int i = 0; i < product.size(); i++) {
			System.out.println(i+1 + ". " + product.get(i));
		}
		
		product.remove(1);
		product.add("Webcam");
		
		System.out.println();
		
		//Display products - updated
		System.out.println("After adding and removing products:");
		for (int i = 0; i < product.size(); i++) {
			
			System.out.println(i+1 + ". " + product.get(i));
		}
		
		System.out.println();
		
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter product name to search: ");
		String productName = scan.nextLine();
		
		int exactIndex = indexOfIgnoreCase(product, productName);
		
		if (exactIndex != -1) {
            System.out.println("Product found: " + product.get(exactIndex));
        } else {
            System.out.println("Product not found.");
        }
        
        scan.close();
        
	}
        
        private static int indexOfIgnoreCase(ArrayList<String> list, String target) {
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).equalsIgnoreCase(target)) {
                    return i;
                }
            }
            return -1;
	}

}
