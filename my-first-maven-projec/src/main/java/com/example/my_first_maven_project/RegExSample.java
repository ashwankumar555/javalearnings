package com.example.my_first_maven_project;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class RegExSample {
	public static void main(String[] args) {
		Pattern pattern = Pattern.compile("w3schools", Pattern.CASE_INSENSITIVE);
	    Matcher matcher = pattern.matcher("Visit W3Schools!");
	    boolean matchFound = matcher.find();
	    if(matchFound) {
	      System.out.println("Match found");
	    } else {
	      System.out.println("Match not found");
	}
	    String num = "12345";
	    if (num.matches("\\d+")) {
	        System.out.println("Only digits");
	    }
	    // Email validation
	    String email = "user@example.com";
	    if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
	        System.out.println("Valid email");
	    }
	}
}
