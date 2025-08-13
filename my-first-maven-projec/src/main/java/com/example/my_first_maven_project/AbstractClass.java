package com.example.my_first_maven_project;

		//Abstract class
		abstract class Game {
		// Abstract method (does not have a body)
			public abstract void playCricket();
		// Regular method
			public void playChess() {
			 System.out.println("Play Chess");
			}
		}
		
		//Subclass (inherit from Game)
		class Cricket extends Game {
		public void playCricket() {
		 // The body of playCricket() is provided here
		 System.out.println("Cricket is my favorite Game");
		}
		}
		
		class AbstractClass {
		public static void main(String[] args) {
		 Cricket obj = new Cricket(); 
		 obj.playCricket();
		 obj.playChess();
		}
		}
