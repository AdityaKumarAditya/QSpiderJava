package class25Oct2025;

public class ConstructorOverloading {

	public static void main(String[] args) 
	{
		Constructor c1 = new Constructor();		//one Constructor will get executed as there is not parameter. 
		Constructor c2 = new Constructor(2);		//passing integer value so int a constructor will get executed. 
		Constructor c3 = new Constructor(2.5);
		Constructor c4 = new Constructor(10, 'A');
		Constructor c5 = new Constructor('B', 45.56);
	}

}

class Constructor
{
public Constructor() 
{
	System.out.println("Zero argument");
}	
public Constructor(int a) {									//change in numbers
	System.out.println("Constructor have single argument");
}
public Constructor(double d) {									//change in numbers
	System.out.println("Constructor have double type argument");
}
public Constructor(int i, char c) {							// change in number and data type
	System.out.println("Constructor have 2 arguments int and char");
}
public Constructor(char c, double d) {							// change in number and data type
	System.out.println("Constructor have 2 arguments char and double");
}
}
