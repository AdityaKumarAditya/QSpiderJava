package classNov062025;

public class NotesClass06Nov2025 {
	
	
	/*
	 
	 		* Object class :- It is an inbuilt class
	 						- Object class is present in java.lang package
	 						- Fully qualified name = java.lang.object
	 						- java.lang package properties can be used without importing
	 						- Object class is super most class in java
	 						- Each and every class is inherits from object class directly or indirectly.
	 						
	 	 			Methods:- There are three important methods of object class
	 								1. toString() - String
	 								2. equals(Object o) - boolean
	 								3. hashcode() - integer
	 			 
	 			 toString():- it gives the memory reference
	 			 			- String representation : fully_qualified _name@integer_value
	 			 			- it can be overridden in child types
	 			 		
	 			 			- Implementation of toString() in Object class.
	 			 				public String toString()
	 			 				{
	 			 					return getClass().getname() + "@" +Integer.toHexString(hashCode());
	 			 				}
	 			 
	 	 
	 	 equals(Object o) :-  equals method is used to compare the object references
	 	 					- it can be overridden.
	 	 					- it compare the hexadecimal value of the memory reference. 
	 	 					- each and every reference variable will have unique hexadecimal value. 
	 	 					
	 	 					public boolean equals (Object obj)
	 	 					{
	 	 						return (this == obj);
	 	 					}
	 				
	 	hashCode(): - 	always it returns unique integer value
	 				- 	it can be overridden with any integer value.
	 				-	there is a contract between equals method and hasCode method that is when equals method is overridden then hasCode method should also be overridden
	 				
	 					public native int hashCode();
	 				
	 				
	 				
	 				
	 							
	 							
	 						
	 * 
	 */

}
