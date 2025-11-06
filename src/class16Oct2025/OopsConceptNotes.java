package class16Oct2025;

public class OopsConceptNotes {

	public static void main(String[] args) {
		/*
		 * Module 1- code and notes are in JavaProgrammingAutomation project....so far topics covered-- if condition, loops, single array, 
		 	arithmetic operators
		 
		 * Date 16 Oct 2025
		 
		   Module 2- JVM- java virtual machine -  memory management
		 			 
		 	* JVM Memories:- 4 areas are present in JVM memory.
		 	
		 			 - Method area     	-- Class static area 	-- stack area		--heap area (always in oval form)
		 			 
		 			 
		 			  * Method area			- all the methods including main method will be stored in method area
		 			  * Class Static area	- Entire class will be loaded/stored in this area. 
		 			  * Stack area			- it is completely responsible for the execution of the program. 
		 			  * Heap Area			- here no static members will be stored in the heap area. 
		 			  
		 	
		 	NOTE :- JRE (Java runtime Environment)- provide environment to java class. - present in RAM
		 			JVM comes under JRE also present in RAM.
		 			
		 			
		 	* compilation & execution of a java program
		 		
		 		Public class 
		 		{
		 			// main method
		 			// statements
		 		}
		 		
		 	Hello.java -> complier -> Hello.class(byte code) -> JVM (interpreter) -> output.  - these files will be stored in ROM (.java, .class)
		 	
		 			RAM - random access memory - purpose - installation & execution of the program
		 			ROM - read only memory - purpose - store the program and it's class files 
		 			
		 			
		 	Class loader - first components of JVM. it is a component which is used to load all the class files stored in ROM into JRE, i.e.RAM.
		 	
		 	
		 	When we write Java code in Eclipse, it is saved in ROM as a .java file.
			When we compile the code, the Java compiler converts it into a .class file (bytecode) — this is also stored in ROM.

			When we run the program, the JRE provides the runtime environment, and the JVM (which runs inside RAM) starts working.
			The JVM uses the Class Loader to load the .class file from ROM into RAM.

			Inside RAM, the JVM divides memory into areas like the Method Area, Heap, and Stack.
			Then, the Execution Engine reads and runs the bytecode line by line.
			Finally, the output is displayed on the console.		 			
		 			
		 	
		 	* Static & Non static Members
		 		
		 		Static:- member/component/variable created using static keyword is called as a static member. 
		 				 3 types:- 
		 				 	*  static variable 		- static int a = 10;
		 				 	*  static method		- 
		 				 	*  static initializer. 
		 			
		 		static variable: - variable defined as static is called static variable
		 						 - static int a = 10;
		 						 - Only global variable can be defined as Static. 
		 						 - any member is created as a static member then that member will have only one value throughout. 
		 						   means that value will not be changed
		 						 - 
		 						 
		 						 class Example
		 						 {
		 						 	static int a;				// all these gets saved in class static area will default values as 0 
		 						 	static String s;			   until value assigned to these variables.
		 						 	static char c;
		 						 }
		 						 
		 		Static Method:	-   
		 						 
		 			
		 */

	}

}
