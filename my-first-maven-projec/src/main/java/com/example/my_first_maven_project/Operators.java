package com.example.my_first_maven_project;

public class Operators {

	public static void main(String[] args) {
		// Arithmetic Operators
		int a = 10, b = 5;
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));
        
        //AssignmentOperators
        //Assignment operators are used to assign values to variables
        int c = 10;
        c += 5;  // c = c + 5
        System.out.println("c += 5: " + c);
        c -= 3;  // c = c - 3
        System.out.println("c -= 3: " + c);
        c *= 2;  // c = c * 2
        System.out.println("c *= 2: " + c);
        c /= 4;  // c = c / 4
        System.out.println("c /= 4: " + c);
        c %= 3;  // c = c % 3
        System.out.println("c %= 3: " + c);
        
        //Relational Operators
        //Relational operators are used to compare two values
        int i = 10, j = 20;
        System.out.println("i == j: " + (i == j));
        System.out.println("i != j: " + (i != j));
        System.out.println("i > j: " + (i > j));
        System.out.println("i < j: " + (i < j));
        System.out.println("i >= j: " + (i >= j));
        System.out.println("i <= j: " + (i <= j));
        
        //Logical Operators
        //Logical operators are used to perform logical operations on boolean values.
        boolean p = true, q = false;
        System.out.println("p && q: " + (p && q));
        System.out.println("p || q: " + (p || q));
        System.out.println("!p: " + !p);
        
        //Ternary (Conditional) Operator
        //The ternary operator is a shorthand for an if-else statement
        int l = 10, m = 20;
        int max = (l > m) ? l : m;
        System.out.println("Maximum value: " + max);
        
        //Bitwise Operator
        //Bitwise operators perform operations on individual bits of integer values
    	int x = 5, y = 3; // x = 0101, y = 0011
        System.out.println("x & y: " + (x & y)); // xND
        System.out.println("x | y: " + (x | y)); // OR
        System.out.println("x ^ y: " + (x ^ y)); // XOR
        System.out.println("~x: " + (~x));       // NOT
        System.out.println("x << 1: " + (x << 1)); // Left shift
        System.out.println("x >> 1: " + (x >> 1)); // Right shift
        
        //Unary Operators
        //Unary operators perform operations on a single operand.
        int k = 5;
        System.out.println("++k: " + (++k)); // Pre-increment
        System.out.println("k++: " + (k++)); // Post-increment
        System.out.println("k: " + k);       // Value after increment
        System.out.println("--k: " + (--k)); // Pre-decrement
        System.out.println("k--: " + (k--)); // Post-decrement
        System.out.println("k: " + k);       // Value after decrement
        
        //Instanceof Operator
        //The instanceof operator is used to test whether an object is an instance 
        //of a specific class or subclass
        String str = "Hello";
        System.out.println("str instanceof String: " + (str instanceof String));
	}
}

/*Output a + b = 15
a - b = 5
a * b = 50
a / b = 2
a % b = 0
c += 5: 15
c -= 3: 12
c *= 2: 24
c /= 4: 6
c %= 3: 0
i == j: false
i != j: true
i > j: false
i < j: true
i >= j: false
i <= j: true
p && q: false
p || q: true
!p: false
Maximum value: 20
x & y: 1
x | y: 7
x ^ y: 6
~x: -6
x << 1: 10
x >> 1: 2
++k: 6
k++: 6
k: 7
--k: 6
k--: 6
k: 5
str instanceof String: true */