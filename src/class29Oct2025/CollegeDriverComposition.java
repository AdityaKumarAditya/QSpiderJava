package class29Oct2025;


//So far we have learn where there was just one depending object ex: User class is separate object, PrimeUser is separate and they both 
//are depending on the amazon class and created a amazon driver to call all of them,


//now we are creating a new object called department which is acting as a dependent and depending of student and college class.


//driver class
public class CollegeDriverComposition 
{
	public static void main(String[] args) 
	{
		College c = new College(123, "HMP School", "Bangalore", new Department("Science", new Student(22, "Aditya", 45.56)));
		c.collegedetails();
		c.dp.departmentDetails();
		c.dp.st.studentDetails();
	}

}


class Student
{
	int sid;
	String sname;
	double smarks;
	
	
	public Student(int sid, String sname, double smarks) 
	{
		this.sid=sid;
		this.sname=sname;
		this.smarks=smarks;
	}
	
	public void studentDetails()
	{
		System.out.println("Student details are:---");
		System.out.println(sid);
		System.out.println(sname);
		System.out.println(smarks);
	}
	
}
	

class Department
{
	String dname; 
	Student st;
	
	public Department(String dname, Student st)
	{
		this.dname=dname;
		this.st=st;
	}
	
	public void departmentDetails()
	{
		System.out.println("Department details are:---");
		System.out.println(dname);
	}
	
}


class College
{
	int collegecode;
	String collegename;
	String clocation;
	Department dp;
	
	public College(int collegecode, String collegename, String clocation, Department dp)
	{
		this.collegecode=collegecode;
		this.collegename=collegename;
		this.clocation=clocation;
		this.dp=dp;
	}
	
	public void collegedetails()
	{
		System.out.println("collge details are....");
		System.out.println(collegecode);
		System.out.println(collegename);
		System.out.println(clocation);
	}
}
