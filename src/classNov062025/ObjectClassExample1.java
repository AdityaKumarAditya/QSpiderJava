package classNov062025;

//driver class
public class ObjectClassExample1 {

	public static void main(String[] args) {
		Employee e = new Employee(1,"Adi", 328573289475l);
		System.out.println(e); // internally toString() of object class. that is why there is address printed if we do not override the toString method of Object class.
		
		
		Employee e1 = new Employee(2, "Kumar", 945436543l);
		System.out.println(e1);
		System.out.println(e.equals(e1));	// before overriding toString() - internally equals() is comparing the hexadecimal value of memory reference (address). here equals method is comparing the address not the variable.
		
		
		System.out.println(e.hashCode());
		System.out.println(e1.hashCode());
		
	}
}

class Employee
{
	int empid;
	String empname;
	long empPhnum;
	
	public Employee(int empid, String empname, long empPhnum)
	{
		this.empid = empid;
		this.empname = empname;
		this.empPhnum = empPhnum;			
	}
	
	@Override
	public String toString()
	{
		return "Employee id: " +empid+ "," + " Employee name: " +empname+ "," + " Employee Phum: " +empPhnum;
	}
	
	@Override
	public boolean equals(Object o) // automatically employee call will be upcasted here
	{
		Employee emp = (Employee) o; // need to down cast
		return this.empid == emp.empid && this.empname.equals(emp.empname) && this.empPhnum == emp.empPhnum;  //used equals because == can not be used to compare strings
	}
	
	@Override
	public int hashCode()
	{
		return empid;
	}
	
}