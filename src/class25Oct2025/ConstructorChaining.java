package class25Oct2025;

import java.util.Scanner;

//driver class
public class ConstructorChaining {

	public static void main(String[] args) 
	{
		Chaining c = new Chaining(10);
		// to reduce the stress of creating multiple objects in main class we use this() in logic class.
		//Chaining c1 = new Chaining(10);
		
	}

}

//logic class
class Chaining{
	
	public Chaining(int a, int b) {
		System.out.println("constructor with 2 argument");
	}
	public Chaining() {
		this (10,20);								// this (10,20) will call constructor with 2 argument  as we are passing the arguments in
		System.out.println("first constructor");
	}
	public Chaining(int i) {
		this();										//here this() is call first constructor method, no argument passed.
		System.out.println("Second constructor");
	}
	
	
}