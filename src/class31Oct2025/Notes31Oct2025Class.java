package class31Oct2025;

public class Notes31Oct2025Class {
	
	/*
	 	Multiple Inheritance: 
	 							* one specialized object inherit the properties from more than one generalized object
	 							* one specialized object can not handle more than one generalized object at the same time. 
	 							
	 								Generalized object <-- Specialized object --> Generalized object
	 							
	 							* Using class multiple inheritance is not possible because one class can not extend multiple class at the same time.
	 							* this is called as Diamond problem in java
	 							* whenever same members are present in all generalized object then compiler will get ambiguity/confusion that 
	 								which member should be inherited in specialized object
	 							* one class can extend only one class at the same time. 
	  							* Multiple inheritance can be achieved using interfaces
	  							
	  	Hybrid inheritance		
	  							* it is combination of different types of inheritance
	  							* Multi-level and Hierarchical inheritance are used together to achieve the hybrid inheritance. 
	  							
	  								A <-- B <-- c
	  								  		<-D
	  								  
	  	
	  	Non-premitive Typecasting/ derived typecasting
	  	
	  							* Converting from one object to another object is called as non premitive Typecasting. 
	  							* two types
	  								1. Upcasting
	  								2. Downcasting
	  							
	  								
	  								1. Upcasting/Generalization
	  									
	  									* creating object for child type and storing it in parent type reference
	  												
	  												Syntax: parent_type reference_variable = new child_type(); 	
	  																			|
	  																	upcasted reference
	  																	
	  									* Inheritance is mandatory to achieve upcasting/generalization.
	  									* upcasting is used to achieve Abstraction
	  									* Using upcasted reference only parent type/generalized object properties can be accessed. 
	  								
	  								2. Downcasting
	  								
	  									* Converting back parent_type to Child_type
	  									* To perform downcasting, upcasting should be done before. 
	  												
	  												Syntax: z
	  									* Here reference variable is called as downcasted reference variable. 
	  									* Using downcasted reference variable child_type properties can be called. 
	  							
	  							
	  							
	  							
	  							
	  							
	 * 
	 */

}
