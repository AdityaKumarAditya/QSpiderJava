package classNov042025;

public class InterfaceDriver2 {

	public static void main(String[] args) {
		Demo10 d = new Demo10();
		d.hellomethod();
		d.hellomethod1();

	}

}


interface Hello1
{
	public void hellomethod();
}

interface Hello2
{
	public void hellomethod1();
}

//child type
class Demo10 implements Hello1, Hello2
{
	@Override
	public void hellomethod()
	{
		System.out.println("Overridden method of Hello");
	}
	
	@Override
	public void hellomethod1()
	{
		System.out.println("Overrridden method of hello 1 interface");
	}
	
}
