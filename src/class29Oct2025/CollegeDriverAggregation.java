package class29Oct2025;

//driver class
public class CollegeDriverAggregation {

	public static void main(String[] args) 
	{
		Collegee cc = new Collegee(1233, "XZY", "Bangalore");   //created an object of college class and passinf parement during constructor call.
		cc.collegeedetails();									// calling method in college class to print the data 
			
		cc.helperMethodForClassCollegee();			// using collegee class variable CC calling helper method, it will call the constructor, go to departmentt class and assign the value to dname. 
		cc.dpt.departmentdetails();					// here we are calling the departmentdetails method to print the details using dpt variable of class deparmentt
		
		cc.dpt.helperMethodForDepartmenttClass();	// same as above but using dpt reference the student class variable st is precent in Department class. 
		cc.dpt.st.studentdetails();
		
		

	}

}

class Studentt
{
	int sid;
	String sname;
	double marks;
	
	public Studentt(int sid, String sname, double marks)
	{
		this.sid=sid;
		this.sname=sname;
		this.marks=marks;
	}
	
	public void studentdetails()
	{
		System.out.println("Student details are: "+sid+ " "+"Student name: "+sname+ " "+"Student marks: "+marks);
	}
}


class Departmentt
{
	String dname;
	Studentt st;
	
	public Departmentt(String dname)
	{
		this.dname=dname;
	}
	public void departmentdetails()
	{
		System.out.println("Department name : "+dname);
	}
	//helper method
	public void helperMethodForDepartmenttClass()
	{
		st = new Studentt(1234, "Aditya", 89.9);
	}
}

class Collegee
{
	int colcode;
	String colname;
	String collocation;
	Departmentt dpt;
	
	public Collegee(int colcode, String colname, String collocation)
	{
		this.colcode=colcode;
		this.colname=colname;
		this.collocation=collocation;
	}
	public void collegeedetails()
	{
		System.out.println("college details are as College code : "+colcode+ " "+"College name : "+colname+" "+"College location is : "+collocation);
		
	}
	//helper method
	public void helperMethodForClassCollegee()
	{
		dpt = new Departmentt("Maths");
	}
}
