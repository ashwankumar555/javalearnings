package com.example.my_first_maven_project;

//Java provides the Scanner class to read user input

import java.util.Scanner;

public class UserInput {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        // Reading a string
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // Reading an integer
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        // Reading a double
        System.out.print("Enter your salary: ");
        double salary = sc.nextDouble();

        // Displaying the input
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        
        //Always close the Scanner object using sc.close() when it's no longer needed to free up resources.
        sc.close();
	}
}

/*Output     Enter your name: Ashwin
Enter your age: 31
Enter your salary: 150000
Name: Ashwin
Age: 31
Salary: 150000.0  */