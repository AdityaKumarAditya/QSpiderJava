package class29Oct2025;

public class NotesClass29OctRelation {

	public static void main(String[] args) 
	{
		/*
		 * - Steps to achieve Has-a-relation
		 								  	-1. Create dependent object
		 								  	-2. create depending object
		 								  	  	- create variable of dependent type
		 								  	-3. instantiating the dependent object. 
		 								  		- Instantiating can be done using 2 different techniques. 
		 								  			-1. early instantiating :- it is a technique used to achieve the composition has-a-relation
		 								  									 - the dependent object will be created when depending object is created
		 								  			
		 								  			-2. Lazy/late instantiating :- it is a technique used to achieve aggregation
		 								  										 - dependent object is created whenever user wants to create not while creating depending object. 
		 								  										 - it is done with the help of "helper method"
		 
		  
		 So far we have learn where there was just one depending object ex: User class is separate object, PrimeUser is separate and they both
		 are depending on the amazon class and created a amazon driver to call all of them,
		 		 
		 now we are creating a new object called department which is acting as a dependent and depending of student and college class.
		 
		 Aggregation: 
		 
		 					Ex: phone has a battery
		 		
		 	 					Phone <--- Battery	
		  	 					Phone -> depending object
		  	 					Battery -> dependent object
		  	 				
		  	 				Ex2: College <--------- Department <----------- Students
		  						 depending      dependent/depending			dependent
		  
		 * 
		 * 
		 */

	}

}
