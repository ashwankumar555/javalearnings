package com.example.my_first_maven_project;

import java.util.HashSet;

public class MixedTypeHashSet {

	public static void main(String[] args) {
		HashSet<Object> mixedSet = new HashSet<>();
        mixedSet.add("Hello");
        mixedSet.add(100);
        mixedSet.add("World");
        mixedSet.add(200);
        mixedSet.add("Hello"); // Duplicate, won't be added
        // Displaying the HashSet
        System.out.println("HashSet contains: " + mixedSet);
        //Removing item from HashSet
        mixedSet.remove(100);
        System.out.println("HashSet contains: " + mixedSet);
        //Cloning HashSet object
        HashSet<Object> mixedSet2 = (HashSet<Object>) mixedSet.clone();
        System.out.println("Cloned HashSet contains: " + mixedSet2);
        //Converting HashSet to Array
        Object[] array = mixedSet.toArray();
        System.out.println("Array: ");
        for (Object obj : array) {
            System.out.println(obj);
        }
        //Accessing String type HashSet
        HashSet<String> stringSet = new HashSet<>();
        stringSet.add("Akhira");
        System.out.println("String HashSet contains: " + stringSet);
        //Accessing Integer type HashSet
        HashSet<Integer> intSet = new HashSet<>();
        intSet.add(555);
        System.out.println("Integer HashSet contains: " + intSet);
	}
}
