package com.example.my_first_maven_project;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashmapExample {
    public static void main(String[] args) {
        // Create a HashMap to store country names and their capitals
        Map<String, String> capitals = new HashMap<>();
        capitals.put("India", "New Delhi");
        capitals.put("USA", "Washington, D.C.");
        capitals.put("Japan", "Tokyo");
        capitals.put("Germany", "Berlin");
        // Access a value using a key
        System.out.println("Capital of India: " + capitals.get("India"));
        // Check if a key exists
        System.out.println("Contains key 'USA': " + capitals.containsKey("USA"));
        // Remove an entry by key
        capitals.remove("Germany");
        // Display the size of the HashMap
        System.out.println("Size of HashMap: " + capitals.size());
        // Iterate over the entries using entrySet()
        System.out.println("All capitals:");
        for (Map.Entry<String, String> entry : capitals.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // Iterate over keys using keySet()
        System.out.println("Countries:");
        for (String country : capitals.keySet()) {
            System.out.println(country);
        }

        // Iterate over values using values()
        System.out.println("Capitals:");
        for (String capital : capitals.values()) {
            System.out.println(capital);
        }
        
        HashMap<String, Integer> people = new HashMap<String, Integer>();

        // Add keys and values (Name, Age)
        people.put("John", 32);
        people.put("Steve", 30);
        people.put("Angie", 33);

        for (String i : people.keySet()) {
          System.out.println("key: " + i + " value: " + people.get(i));
        }
    }
}

