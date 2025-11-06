package class24Oct2025;

public class ConstructorExm4 {

	public static void main(String[] args) 
	{
		Example4 ex = new Example4(10, 4.5);

	}

}

//logic class
class Example4 
{
		//non static global variables
	int i;
	double d;
		// parameterized constructor.
	public Example4(int i, double d)
	{
		this.i = i;				// this - it is used to give the reference to current class non static variable while using the same variable names. 
		this.d = d;
		System.out.println(i);
		System.out.println(d);
		
	}
}
