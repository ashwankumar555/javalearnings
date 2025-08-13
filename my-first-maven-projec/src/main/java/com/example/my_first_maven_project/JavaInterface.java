package com.example.my_first_maven_project;

		 interface Bank {
		    float rateOfInterest();
		}
		
		 class SBI implements Bank {
		    @Override
		    public float rateOfInterest() {
		        return 9.15f;
		    }
		}
		
		 class PNB implements Bank {
		    @Override
		    public float rateOfInterest() {
		        return 9.7f;
		    }
		}
		
		public class JavaInterface {
		    public static void main(String[] args) {
		        Bank bank = new SBI();
		        System.out.println("SBI ROI: " + bank.rateOfInterest());
		
		        bank = new PNB();
		        System.out.println("PNB ROI: " + bank.rateOfInterest());
		    }
		}
