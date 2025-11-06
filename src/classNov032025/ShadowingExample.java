package classNov032025;


//driver class
//Static variables and static methods are being used for shadowing
public class ShadowingExample 
{

	public static void main(String[] args) 
	{
		Employee e = new Employee();
		e.companymethod();
		System.out.println(e.companyname);

	}

}

//parent type
class Company 
{
	static String companyname =  "Aditya";
	public static void companymethod()
	{
		System.out.println("static company method of parent type");
	}
}


// employee
class Employee extends Company
{	
	//Variable shadowing - if we are using static variable and static method it is called as shadowing eventhough it looks like overriding but it's not overriding because we are usinf static 
	static String companyname =  "Choudhary";
	//Method shadowing - 
	public static void companymethod()
	{
		System.out.println("static company method of child type");
	}	
}