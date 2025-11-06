package class24Oct2025;

public class ConstructorExample2 {

	public static void main(String[] args) 
	{
		Test t = new Test();							// LHS is class name //RHS is constructor
		t.hello();

	}

}

class Test
{
	//no argument constructor
	public Test()											//no need to call the constructor since they are called while creating an object. 
	{
		System.out.println("no argument constructor");
	}
	// method of Test class. 
	public void hello()
	{
		System.out.println("hello method of test class. ");	
	}
}
