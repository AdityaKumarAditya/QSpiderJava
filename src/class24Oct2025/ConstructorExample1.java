package class24Oct2025;

//driver class

public class ConstructorExample1 {

	public static void main(String[] args) 
	{
		Demo d = new Demo();		//constructor initialization and creation. 
		d.hello();					// method calling using an object. 

	}

}


//logic class
class Demo						// this class has a default constructor 
{
	/* public Demo()
	  	{						// this is how it is written by the compiler by-default 
	  
	 	}
	 */
	public void hello()
	{
		System.out.println("hello method in demo class");
	}
}
