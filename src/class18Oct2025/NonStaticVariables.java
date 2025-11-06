package class18Oct2025;

public class NonStaticVariables 
{
	public static void main(String[] args) 
		{
			NonStatic obj = new NonStatic();
			System.out.println(obj.a);
			System.out.println(obj.c);
			System.out.println(obj.d);
		}	
}

class NonStatic
{
	//non static global variable
	int a = 10;		
	char c = 'A';
	double d = 20.567;	
}