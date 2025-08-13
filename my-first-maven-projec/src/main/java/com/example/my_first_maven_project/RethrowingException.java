package com.example.my_first_maven_project;

public class RethrowingException {

	public static void main(String[] args) {
		try {
            processFile("data.txt");
        } catch (Exception e) {
            System.out.println("Exception handled in main: " + e.getMessage());
        }
    }

    public static void processFile(String filename) throws Exception {
        try {
            // Simulate file processing
            if (filename == null) {
                throw new NullPointerException("Filename cannot be null.");
            }
        } catch (NullPointerException e) {
            System.out.println("Exception caught in processFile: " + e.getMessage());
            throw e; // Rethrow the exception
        }

	}

}
