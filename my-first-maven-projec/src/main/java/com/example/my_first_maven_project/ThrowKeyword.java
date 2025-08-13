package com.example.my_first_maven_project;

public class ThrowKeyword {

	public static void main(String[] args) {
		
		//Throwing an ArithmeticException
		int a = 10;
        int b = 0;
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        System.out.println(a / b);
        
        //Throwing an IllegalArgumentException
        int number = -5;
        if (number < 0) {
            throw new IllegalArgumentException("Number must be non-negative.");
        }
        System.out.println("Number is: " + number);

	}

}
