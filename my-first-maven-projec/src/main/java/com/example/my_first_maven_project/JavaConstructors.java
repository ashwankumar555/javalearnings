package com.example.my_first_maven_project;

public class JavaConstructors {
	int x;
	int modelYear;
	String modelName;
	  public JavaConstructors(int y) {
	    x = y;
	  }
	  public JavaConstructors(int year, String name) {
		    this.modelYear = year;
		    this.modelName = name;    
		  }
	public static void main(String[] args) {
		JavaConstructors obj = new JavaConstructors(5);
		JavaConstructors obj2 = new JavaConstructors(2025, "Volvo");  //Constructor overloading
		System.out.println(obj.x);
		System.out.println("Car Year: " +obj2.modelYear +" "+"Car Name: "+obj2.modelName);
	}
}
