package class24Oct2025;

public class ConstructorExample3 {


		public static void main(String[] args) 
		{
			ParameterizedExm t = new ParameterizedExm(1,'a');							// passing an argument in a constructor. 
			t.hello();
		}
	}

	class ParameterizedExm
	{
		//parameterized constructor. 
		public ParameterizedExm(int a, char b)											//no need to call the constructor since they are called while creating an object. 
		{
			System.out.println("no argument constructor");
			System.out.println(b);
			System.out.println(a);
		}
		// method of Test class. 
		
		public void hello()
		{
			System.out.println("hello method of test class. ");	
		}
	}
