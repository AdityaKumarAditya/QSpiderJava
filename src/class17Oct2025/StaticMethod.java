package class17Oct2025;

public class StaticMethod 								//Entire class will be loaded in static class area.
{
	
	
	public static void hello()						//Methods will be loading in Method area of JVM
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

 class Method2
{
	 
 public static void Demo()							//Methods will be loading in Method area of JVM
 {
	 System.out.println("Method2 from MethodClass");
 }
}

