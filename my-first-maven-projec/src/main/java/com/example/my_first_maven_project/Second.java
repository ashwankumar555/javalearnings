package com.example.my_first_maven_project;

public class Second {

	public static void main(String[] args) {
		FirstClass obj = new FirstClass();
		FirstClass obj2 = new FirstClass();		//We can create multiple objects for a Class
		obj.y = 18;                             //assigning value to a varaiable using object reference
		System.out.println(obj.x);
		System.out.println(obj.y);
		obj.x = 99;								//dynamically overriding varaibale value using object reference
		System.out.println(obj.x);
		System.out.println(obj.breed);
		System.out.println(obj.count);			//Calling static variable from object created for the Class
		System.out.println(FirstClass.count);   //Calling static variable from Class type object
		System.out.println(obj.getName());  
		System.out.println(obj.radius);
		System.out.println(obj.getCar(7));
		System.out.println(FirstClass.getCar(55));
		System.out.println(obj2.x);				//We can print the same variable using other objects created
		System.out.println(obj2.y);	
	}
}
