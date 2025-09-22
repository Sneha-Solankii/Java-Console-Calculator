package com.demo;
import java.util.Scanner;

public class ConsoleCalculator {

		    // Addition
		    public static double add(double a, double b) {
		        return a + b;
		    }

		    // Subtraction
		    public static double subtract(double a, double b) {
		        return a - b;
		    }

		    // Multiplication
		    public static double multiply(double a, double b) {
		        return a * b;
		    }

		    // Division with zero check
		    public static double divide(double a, double b) {
		        if (b == 0) {
		           		            return Double.NaN; // Not a Number
		        }
		        return a / b;
		    }

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        while (true) {
		            System.out.println("\n--- Console Calculator ---");
		            System.out.println("1. Addition (+)");
		            System.out.println("2. Subtraction (-)");
		            System.out.println("3. Multiplication (*)");
		            System.out.println("4. Division (/)");
		            System.out.println("5. Exit");
		            System.out.print("👉 Choose an option: ");
		            int choice = sc.nextInt();

		            if (choice == 5) {
		                System.out.println("👋 Exiting... Goodbye!");
		                break;
		            }

		            System.out.print("Enter first number: ");
		            double num1 = sc.nextDouble();

		            System.out.print("Enter second number: ");
		            double num2 = sc.nextDouble();

		            double result = 0;

		            switch (choice) {
		                case 1 -> result = add(num1, num2);
		                case 2 -> result = subtract(num1, num2);
		                case 3 -> result = multiply(num1, num2);
		                case 4 -> result = divide(num1, num2);
		                default -> System.out.println("❌ Invalid choice. Try again.");
		            }

		            System.out.println("✅ Result: " + result);
		        }

		        sc.close();
		    
	}

}
