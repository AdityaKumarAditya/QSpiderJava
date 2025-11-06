package class30Oct2025;

//driver class
public class MultiLeveInheritanceDriver {

	public static void main(String[] args) 
	{
		A a = new A();
		a.hello();
		
		B b = new B();
		b.demo();
		b.hello();
		
		C c = new C();
		c.demo();
		c.hello();
		c.test();
	}

}


class A
{
	public void hello()
	{
		System.out.println("This is hello method of A");
	}
}

class B extends A
{
	public void demo()
	{
		System.out.println("Demo method of B");
	}
}

class C extends B
{
	public void test()
	{
		System.out.println("Test method of c");
	}
}