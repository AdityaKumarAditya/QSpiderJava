package classNov032025;


//Driver Class
//Runtime Polymorphism

public class MethodOverridingExample {

	public static void main(String[] args) {
		Demo d = new Demo();
		d.demomethod();
		d.hellomethod();
		d.test();
		
		System.out.println("....................................");
		//need need to create an object of parent type class to call the methods of Hello class. 
		Hello h = new Hello();
		h.hellomethod();
		h.test();

	}

}

//parent type
class Hello
{
public void hellomethod()
{
	System.out.println("Hello method of parent type");
}
public void test()
	{
		System.out.println("Test method of parent type");
	}
}

//Child type
class Demo extends Hello
{
	public void demomethod()
	{
		System.out.println("Demod method of child type");
	}
	
	
	@Override					//this annotation will compare bother hellomethod from parent and type type.
	public void hellomethod()
	{
		System.out.println("Hello method of child type");
	}
	
	
	@Override
	public void test()
	{
		System.out.println("Test method of child type");
	}
	
}