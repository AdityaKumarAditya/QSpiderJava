package class31Oct2025;

public class NonPrimitiveDriver {

	public static void main(String[] args) 
	{
		Employee emp = new Employee(12, "Aditya",65000, 123435535l);
		
				 emp.employeedetails();
				 emp.companydetails();
				 
				 
				 //upcasting - creating child type object and storing it in parent type object. 
				// C is upcasted reference
				 
				 Company c = new Employee(2, "Adi", 8900.60, 4309543543l);  // achieving upcasting
				 c.companydetails();
				 
				 //down casting -- Child_type reference_variable = (Child_type)upcasted reference;
				 Employee e = (Employee)c;
				e.employeedetails();
				e.companydetails();
	}

}

//Parent
class Company
{
	int companycode;
	String companyname;
	String companyaddress;
	
	public Company(int companycode, String companyname, String companyaddress )
	{
		this.companycode=companycode;
		this.companyname=companyname;
		this.companyaddress=companyaddress;
	}
	
	public void companydetails()
	{
		System.out.println("Companycode: "+companycode+ " "+"Company name: "+companyname+ " "+"Company address: "+companyaddress);
	}
}

//Child
class Employee extends Company
{
	int empid;
	String empname;
	double empsalary;
	long empphnum;
	
	public Employee(int empid, String empname, double empsalary, long empphnum)
	{
		super(123, "ADAC", "Munich");
		this.empid=empid;
		this.empname=empname;
		this.empsalary=empsalary;
		this.empphnum=empphnum;
	}

	public void employeedetails()
	{
		System.out.println("Employee id: "+empid+ " "+"Employee name: "+empname+ " "+"Employee salary: "+empsalary+ " "+"Employee phone number: "+empphnum);
	}
	
	
}
