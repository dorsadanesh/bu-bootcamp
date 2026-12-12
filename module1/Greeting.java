package module1;

import java.util.Scanner; 

public class Greeting { 
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); 
        System.out.print("What is your name? "); 
        String name = scanner.nextLine(); 
        System.out.println("Hello, " + name + "! Welcome to the program, as a Software Engineer, you're in the right place."); 
        scanner.close(); 
    } 
} 