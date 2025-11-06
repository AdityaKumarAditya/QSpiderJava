package classNov052025;

//Driver class
public class AbstractionDriver {

	public static void main(String[] args) 
	{
		// Utilization layer
		//up-casting(generalization) is used here to achieve the abstraction
		Hello h = new Demo();
		h.test();
		h.test1(24);

	}

}

//abstract layer
abstract class Hello
{
	abstract public void test();
	abstract public void test1(int a);
}

//implementation layer
class Demo extends Hello
{
	@Override
	public void test()
	{
		System.out.println("Test method");
	}
	@Override
	public void test1(int a)
	{
		System.out.println("Test 1 method");
	}
}

