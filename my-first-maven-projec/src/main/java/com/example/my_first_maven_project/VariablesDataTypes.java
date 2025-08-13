package com.example.my_first_maven_project;

public class VariablesDataTypes {

	public static void main(String[] args) {
		int age = 30;
		float salary = 300000.50f;				//should end with f
		double ctc = 2400000.79d;				//ending with d is optional
		char band = 'A';						//Allowed only one character
		boolean isGood = true;					//True or False
		String name = "Akhira";				
		byte EmpSection = 127;					//Whole numbers from -128 to 127
		short Empid = 32767;					//Whole numbers from -32,768 to 32,767
		long distanceToMoon = 384_400_000L;		//Long integer
		System.out.println("Age: " + age);
		System.out.println("Salary: " + salary);
		System.out.println("CTC: " + ctc);
		System.out.println("Band: " + band);
		System.out.println("Is he good associate: " + isGood);
		System.out.println("Employee name: " + name);
		System.out.println("Employee Section: " + EmpSection);
		System.out.println("Employee ID: " + Empid);
		System.out.println("Employee distance from Moon: " + distanceToMoon);
	}

}

/* Age: 30
Salary: 300000.5
CTC: 2400000.79
Band: A
Is he good associate: true
Employee name: Akhira
Employee Section: 127
Employee ID: 32767
Employee distance from Moon: 384400000  */



