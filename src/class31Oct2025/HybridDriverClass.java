package class31Oct2025;

public class HybridDriverClass {

	public static void main(String[] args) 
	{
		Demo2 d = new Demo2();
		d.demomethod();
		d.demo1method();
		d.demo2method();
		
		
		
		Demo3 d3 = new Demo3();
		d3.demomethod();
		d3.demo1method();
		d3.demo2method();
		d3.demo3method();
		
		
		Demo4 d4 = new Demo4();
		d4.demomethod();
		d4.demo1method();
		d4.demo2method();
		d4.demo4method();
				

	}

}


class Demo
{
	public void demomethod()
	{
	System.out.println("Demo class");
	}
}

class Demo1 extends Demo
{
	public void demo1method()
	{
	System.out.println("Demo1 class");
	}
}

class Demo2 extends Demo1
{
	public void demo2method()
	{
	System.out.println("Demo2 class");
	}
}

class Demo3 extends Demo2
{
	public void demo3method()
	{
	System.out.println("Demo3 class");
	}
}

class Demo4 extends Demo2
{
	public void demo4method()
	{
	System.out.println("Demo4 class");
	}
}




