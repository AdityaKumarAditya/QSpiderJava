package class24Oct2025;

public class ConstructorExm5 
{

	int a = 20;    // non static global variable
	public void hello()
	{
		int a = 50;
		System.out.println(this.a);  // 20 global variable value - 20
		System.out.println(a);		// local variable value 	- 50		
		
	}
	public static void main(String[] args) 
	{
		
		ConstructorExm5 ex = new ConstructorExm5();
		ex.hello();
		System.out.println(ex.a);		// global variable a=20
		
		
		// This keyword is used to differentiate between local and non static  global variable whenever they have the same name. 

	}

}
