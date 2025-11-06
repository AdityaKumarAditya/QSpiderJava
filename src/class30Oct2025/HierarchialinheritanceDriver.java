package class30Oct2025;

public class HierarchialinheritanceDriver 
{
	public static void main(String[] args) 
	{											
		Program2 p2 = new Program2();		//P2 have properties of p1 and p2 not p3 as there is no relation
		p2.hello();
		p2.demo();
		
		Program3 p3 = new Program3();		//P3 have properties of p1 and p3 not p2 as there is no relation
		p3.test();
		p3.hello();
		
		Program1 p1 = new Program1();		//p1 do not have properties on anyone and it does not have any relation with P2 and p3
		p1.hello();
		

	}

}



//Generalized object
class Program1
{
	public void hello() 
	{
		System.out.println("hello method of program 1");
	}
}


//specialized object
class Program2 extends Program1
{
	public void demo() 
	{
		System.out.println("demo method of program 2");
	}
}


//specialized object
class Program3 extends Program1
{
	public void test() 
	{
		System.out.println("test method of program 3");
	}
}

