package class17Oct2025;

public class Notes {

	public static void main(String[] args) {
		/*
		 	Static Method:
		 					- static method is created using static keyword as an identifier
		 					- memory will be allocated in Method area
		 					- can be called directly using method name including parameters.- if present in the same class.
		 					- if present in different class- should be called with class reference name. 
		 					
		 					
		 					
		 					public class StaticMethod 								//Entire class will be loaded in static class area.
							{
		 					
		 					public static void hello()								//Methods will be loading in Method area of JVM
								{
									System.out.println("static hello method");
								}

							public static void main(String[] args) 
								{
		 							//calling static method of same class
		 							hello();
		
									//calling static method of another class. 
		 							Method2.Demo();
								}

							}
							
			
			Static Initializer:
							- 2 types of initializer
		  					- single line static initializer - (static int a = 10;) - static variable declared and initialized in the single line.
		  						- Memory is assigned only once. 
		  						- static variable can be accessed in different class using their class name.
		  						  classname.variable;
		  						
		  					- Multiline static initializer  - static variable declared and initialized in the multi line within a block {}.
		  					- multiline static initializer can't be accessed 
		  					- multiline static initializer will be executed before main method. 
		  					- multiple static blocks will get executed order wise from top to bottom.
		  						 static
		  						 {
		  						 	int a = 10;
		  						 	double d = 2.5;
		  						 	String s = "Aditya";
		  						 	System.out.println("Static method");
		  						 	
		  						 	
		  						 }
		  							
		  							
		  							
		 * 		
		 */

	}

}
