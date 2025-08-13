package com.example.my_first_maven_project;

public class WrapperClasses {

	public static void main(String[] args) {
		Integer myInt = 555;
	    Double myDouble = 5.99;
	    Float myFloat = 5.123f;
	    Character myChar = 'A';
	    Byte myByte = 1;
	    Number newNumber = 55;
	    System.out.println(myInt.intValue());
	    System.out.println(myDouble.doubleValue());
	    System.out.println(myChar.charValue());
	    System.out.println(myFloat.floatValue());
	    System.out.println(myByte.byteValue());
	    System.out.println(newNumber.toString());
	    //Converting to String
	    String myString = myInt.toString();
	    System.out.println(myString.length());
	}
}
