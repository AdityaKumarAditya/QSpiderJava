package classNov052025;

//Driver class
public class UpcastingDriver {

	public static void main(String[] args) {
		Hello112 h = new Test();		//using upcasting only child type method can be called not parent type.
		h.hellomethod(); 				//runtime polymorphism - compiling method from Hello112 but during execution test class method is resulting 
										// for the security reason we are not creating an object of a child class becuase then there is no meaning of abstraction.
			
		//to call the method from parent create an object of parent class Hello112
		//Hello112 h1 = new Hello112();   //- if do not need to create an object of parent type just use super keyword. 
		//h1.hellomethod();
		
	}

}

class Hello112
{
	int a = 20;
	public void hellomethod()
	{
		System.out.println("Hello method of parent type");
	}
}

class Test extends Hello112
{
	public void hellomethod()
	{	
		System.out.println(super.a);
		super.hellomethod();						// used in the child type method to call immediate parent type method. 
		System.out.println("Overwridden method");
	}
}