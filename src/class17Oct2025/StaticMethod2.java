package class17Oct2025;

public class StaticMethod2 
{
	public static void method1()
	{
		System.out.println("Method1");
	}
	
	
	static
	{
		System.out.println("Static method");		// static block always execute first before even main method. 
	}
	
	
	static void method2()
	{
		System.out.println("Method 2");
	}
	

	public static void main(String[] args) 
	{
		method1();
		method2();

	}

}
