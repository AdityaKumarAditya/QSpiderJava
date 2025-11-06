package classNov042025;

public class NotesClass04Nov2025 {
	
	/*
	 
	 
	 
	 		*Abstract class and interface
	 		
	 		* abstract class	- incomplete	- class which is declared using abstract keyword is called as abstract class. 
	 									  		- Used to support the abstract method
	 									  		- used to achieve the abstraction.
	 									  
	 									  			Syntax: abstract class nameOfTheClass
	 									  				{
	 									  					//code
	 									  				}
	 									  		- abstract class cannot be instantiated. (can not create an object of abstract class)
	 									  			
	 						Concrete class	  	- class which is declared without using  abstract keyword is called as concrete class. 		
	 						
	 			abstract class can contain:	  	1. only abstract methods
	 									  		2. only concrete methods
	 									  		3. both abstract and concrete methods. 
	 									  
	 									  		- Static members of abstract class can be called using abstract class name. 
	 									  		- non-static members of abstract class can be called by instantiating the child type.
	 									  		- If any class inherit from abstract class then all abstract method presenting in class should be overridden in child type class.
	 									  
	 				   	   abstract method:     - Method which has only method declaration but not method implementation is called as abstract method
	 				   					  		- it is created using abstract keyword in the abstract class. 
	 											
	 												Syntax: abstract access_specifier return_type methodname([arguments]); 
	 									  
	 									  		- if any class contains abstract method then that class should be declare as abstract class. 
	 									  		- only non static methods are used as abstract 
	 									  		- no implementation only declaration for abstract method. 
	 									  		
	 					   Concrete method: 	- Method which has both method declaration and implementation is called as concrete method.
	 									  		- static and non static concrete method can be used. 		
	 									  				Syntax: 
	 									  		
	 							 Interface:		- It is type in java where variables are by default static and final and methods are abstract
	 											- Interface can contain both abstract and concrete methods
	 										
	 													syntax: interface NameofTheInterface
	 														{
	 															//code
	 														}
	 										
	 											- interface cannot be instantiated
	 											- interface do not have any constructor only in the classes (no user defined constructor).
	 											- if a class is inheriting from an interface then we need to use implements keyword is used to achieve the inheritance. 
	 											- One class can implements multiple interfaces at the same time (means one class which is interface type can inherit multiple class should be dfined as interface)
	 											- multiple inheritance can be achieved by making generalized object as interface. 		
	 											- interface will never inherit from any classes in java. 
	 											- One interface can inherit from another interface (extends keyword is used)
	 											- one class can extend a class and implements interfaces.
	 												
	 																					
	 								  Note: 	- if any variable is declared as final, the value of that variable cannot be changed
	 		
	 		
	 		
	 */

}
