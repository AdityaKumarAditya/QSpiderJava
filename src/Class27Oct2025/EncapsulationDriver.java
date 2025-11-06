package Class27Oct2025;

//driver class
public class EncapsulationDriver 
{
	public static void main(String[] args)
	{
		Encapsulation e = new Encapsulation();
		
		e.setId(100);
		System.out.println("after assigning the value " +e.getId());  // 100
		
		e.setName("Aditya");
		System.out.println("Name "+e.getName());						// Aditya
		
		e.setPhnum(8435743987543l);
		System.out.println("phone number " + e.getPhnum());				//8435743987543
	}

}



//logic class
class Encapsulation
{
	//data member of the class
	//declaring data members using private keyword. 
	private int id;
	private String name;
	private long phnum;
	
	
	//getter method
	public int getId()
	{
		return id;
	}
	public String getName()
	{
		return name;
	}
	public long getPhnum()
	{
		return phnum;
	}
	
	
// setter method
	public void setId(int id) 
	{
		this.id=id;
	}
	public void setName(String name) 
	{
		this.name = name;
	}
	public void setPhnum(long phnum)
	{
		this.phnum = phnum;
	}
}
