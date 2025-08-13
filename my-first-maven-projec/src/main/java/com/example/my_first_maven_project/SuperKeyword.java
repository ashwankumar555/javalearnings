package com.example.my_first_maven_project;

class Bird {
	  public void animalSound() {
	    System.out.println("The bird makes a sound");
	  }
	  Bird() {
		    System.out.println("Bird is created");
		  }
	}
	class Crow extends Bird {
	  public void animalSound() {
	    super.animalSound(); // Call the parent method
	    System.out.println("The crow says: kaaww kaaww");
	  }
	  Crow() {
		    super(); // Call parent constructor
		    System.out.println("Crow is created");
   }
	}
	public class SuperKeyword {
	  public static void main(String[] args) {
	    Crow myCrow = new Crow();
	    myCrow.animalSound();
	  }
	}