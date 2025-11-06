package classNov042025;


		//driver class
public class AbstractClassDriver 
{
	public static void main(String[] args) 
	{
		Demo d = new Demo();
		d.abstractmethod();
		d.hellomethod();
		
		
		System.out.println("-------------------------------------------");
		
		Demo1 d1 = new Demo1();
		d1.abstractmethod();
		d1.hellomethod();
		
		Hello.staticmethod();     // we can use the abstract class reference but cannot create an object. 
	}
}

		//parent type
abstract class Hello
{
		//abstract method
	abstract public void abstractmethod();				// use of this- whenever there is one common method is being used in different class (override), then declare that method as abstract. implementation class have the same method then declare the class as abstract and  and pass the parameter differently 
	
		//concrete method
	public void hellomethod()
	{
		System.out.println("Hello method of class Hello - Non static");
	}
	
		//static method
	public static void staticmethod()
	{
		System.out.println("Static method of Hello class");
	}
}

		// class type
class Demo extends Hello
{
	@Override 
	public void abstractmethod()
	{
		System.out.println("Abstract method is overridden in demo class");
	}
}

class Demo1 extends Hello
{
	@Override
	public void abstractmethod()
	{
		System.out.println("abstract method overridden in Demo1 class");
	}
}
