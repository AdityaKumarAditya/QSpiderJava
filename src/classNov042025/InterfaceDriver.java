package classNov042025;

//driver
public class InterfaceDriver 
{
	public static void main(String[] args) 
		{
		 	Student s = new Student();
		 	
		 	// calling overridden method using a reference variable of class as we can not instantating interface means can not create an object of interface class. 
		 	s.abstractmethod();
		 	
		 	// calling non static/default method of an interface using child type reference which is object. 
		 	s.nonstaticmethod();
		 	
		 	//using class reference to call static method of an interface
		 	//calling static members using interface
		 	College.staticmethod();
		 	System.out.println(College.a);
		}

}


//interface  -- parent type
interface College
{
	//by default it becomes static and final variable. 
	int a = 10;
	
	//abstract method : by default this method becomes abstract.
	public void abstractmethod();
	
	//static concrete method
	public static void staticmethod()
	{
		System.out.println("Static concrete method of interface");
	}
	
	
	//non static concrete method --> default method
	public default void nonstaticmethod()
	{
		System.out.println("non static / default mathod of an interface");
	}
}


// child type
class Student implements College
{

	@Override
	public void abstractmethod() 
	{
		System.out.println("Overridden method of an interface -> abstractmethod");
	}
	
	
	
}











