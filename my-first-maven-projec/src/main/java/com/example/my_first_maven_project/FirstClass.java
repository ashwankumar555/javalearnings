package com.example.my_first_maven_project;

public class FirstClass {
	int x = 5;
	int y;
	String breed =  "King";  // Instance attribute
    static int count = 5;  // Static attribute
    private String area = "Kingdom";  //We can't access this variable outside of this class. 
    								//For ex: We can't access this variable from Second class
    private String name = "NewKingdom";
    final double radius = 12345678d;
    private static int carCount = 55;
    
    //In order to access private variable outside of that class, we need to define setter() and getter() methods
    //of public type
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    
    /*public void Circle(double radius) {
        this.radius = radius;
    }     this will result in compile error*/
    
    public static int getCar(int carCount)
    {
    	return carCount;
    }
    
}
