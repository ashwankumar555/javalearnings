package com.example.my_first_maven_project;

class OuterClass {
	  int x = 10;

	  private class InnerClass {
	    int y = 5;
	  }
	  static class StaticInnerClass {
		    int z = 55;
		  }
	  class InnerClass2 {
		    public int myInnerMethod() {
		      return x;
		    }
	  }
	}
	public class PrivateInnerClass {
	  public static void main(String[] args) {
	    OuterClass myOuter = new OuterClass();
	    System.out.println("Value from Outer Class: " + myOuter.x);
	    //OuterClass.InnerClass myInner = myOuter.new InnerClass();
	    //System.out.println(myInner.y);
	    //InnerClass obj2 = new InnerClass();
	    PrivateInnerClass obj = new PrivateInnerClass();
	    //An inner class can also be static, which means that you can access it without creating 
	    //an object of the outer class
	    OuterClass.StaticInnerClass obj2 = new OuterClass.StaticInnerClass(); 
	    System.out.println("Value from Static Inner Class: " + obj2.z);
	    OuterClass.InnerClass2 obj3 = myOuter.new InnerClass2();
	    System.out.println("Calling Inner Class with Outer Class reference: " + obj3.myInnerMethod());
	  }
	}
	