package classNov052025;

//driver class
public class AbstractionExample2 {

	// USing interface we can achieve 100% abstraction as interface do not inherit the properties of another class. but abstract class does 
	
	
	public static void main(String[] args) {
		// Utilization layer
		//Up-casting or Generalization
		ParentType p = new ChildType();
		p.method1();
		p.method2();
	}

}

//Abstract layer
interface ParentType
{
	public void method1();
	public void method2();
}

//Implementation layer
class ChildType implements ParentType
{	
	@Override
	public void method1()
	{
		System.out.println("Method 1 is overridden");
	}
	
	@Override
	public void method2()
	{
		System.out.println("Method 2 is overridden");
	}
}