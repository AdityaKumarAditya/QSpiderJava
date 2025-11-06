package class18Oct2025;

public class NonStaticMethods {

	public static void main(String[] args) {
		
		NonStatic1 obj = new NonStatic1();
		obj.nonstatic1();
		obj.nonstatic2();

	}

}

//  My understanding so far is, is this correct? any variable or method is static we can call them using their name or class reference(if different class) 
//  if variable or method is non static we need to create an object to use them. 

class NonStatic1
{
	void nonstatic1()
	{
		System.out.println("non static method 1");
	}
	
	int nonstatic2()
	{
		System.out.println("non static method 2");
		return 10;
	}
}
