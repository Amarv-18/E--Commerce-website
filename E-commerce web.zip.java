package Project1;

import java.util.Scanner;

public class Project {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Stored credentials
	        String username = "Amar";
	        String password = "Amar@";

	        // --- LOGIN ---
	        System.out.println("=== LOGIN ===");
	        System.out.print("Enter username: ");
	        String enteredUser = sc.nextLine();

	        System.out.print("Enter password: ");
	        String enteredPass = sc.nextLine();

	        if (enteredUser.equals(username) && enteredPass.equals(password)) {
	            System.out.println("Login Successful! Welcome, " + username);
	            homepage(sc); // Go to homepage
	        } else {
	            System.out.println("Incorrect username or password!");
	        }

	        //sc.close();
	    }

	    // Homepage login
	    public static void homepage(Scanner sc) {
	       
	        System.out.println("Welcome to the E-Commerce Store!");
	        System.out.println("Available Categories:");

	        // Categories
	        String[] categories = {"Electronics", "Clothing", "Groceries", "Sports materials"};

	        // Show categories
	        for (int i = 0; i < categories.length; i++) {
	            System.out.println((i + 1) + ". " + categories[i]);
	        }

	        // Choose category
	        System.out.print("Select category number: ");
	        int catChoice = sc.nextInt();
	        sc.nextLine(); // consume newline

	        // Show products based on category
	        if (catChoice == 1) {
	            showProducts(sc, "Electronics",
	                    new String[]{"Mobile", "Laptop", "Headphones"},
	                    new int[]{15000, 55000, 2000});
	        } else if (catChoice == 2) {
	            showProducts(sc, "Clothing",
	                    new String[]{"T-Shirt", "Jeans", "Jacket"},
	                    new int[]{500, 1200, 2500});
	        } else if (catChoice == 3) {
	            showProducts(sc, "Groceries",
	                    new String[]{"Rice (1kg)", "Wheat (1kg)", "Oil (1L)"},
	                    new int[]{60, 50, 150});
	        } else if(catChoice == 4) {
	        	showProducts(sc, "Sports materials",
	        			new String[] {"pad", "ball", "bat", "Helmet"},
	        	        new int[] {450,200, 1000, 500});
	        }
	        else {
	            System.out.println("Invalid category choice!");
	        }
	    }

	    // Show products and handle order
	    public static void showProducts(Scanner sc, String category, String[] products, int[] prices) {
	        System.out.println("\nProducts in " + category + ":");

	        // Display products
	        for (int i = 0; i < products.length; i++) {
	            System.out.println((i + 1) + ". " + products[i] + " - ₹" + prices[i]);
	        }
	    
	        // Choose product
	        System.out.print("Select product number: ");
	        int prodChoice = sc.nextInt();
	        sc.nextLine(); // consume newline

	        if (prodChoice < 1 || prodChoice > products.length) {
	            System.out.println("Invalid product choice!");
	            return;
	        }

	        String selectedProduct = products[prodChoice - 1];
	        int productPrice = prices[prodChoice - 1];

	        // Quantity
	        System.out.print("Enter quantity: ");
	        int qty = sc.nextInt();
	        sc.nextLine(); // consume newline

	        // Calculate total
	        int total = productPrice * qty;

	        // Show total
	        System.out.println("\nYou selected: " + selectedProduct + " x" + qty);
	        System.out.println("Total Price: ₹" + total);

	        // Confirm order
	        System.out.print("Confirm order? (yes/no): ");
	        String confirm = sc.nextLine();
	    
	        if (confirm.equalsIgnoreCase("yes")) {
	            System.out.println("Order placed successfully!");
	        }else{
	        	System.out.println("order cancelld.");
	      }
	    }
}