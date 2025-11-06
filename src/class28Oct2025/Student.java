package class28Oct2025;

//dependent object
public class Student 
{
	int sid;
	String sname;
	double smarks;
	
	//creating constructor to initialization the value to variables. 
	public Student(int sid, String sname, double smarks)
	{
		this.sid = sid;
		this.sname = sname;
		this.smarks = smarks;
	}
	//printing details of the students
	public void studentdetails()
	{
		System.out.println("Student id: "+sid);
		System.out.println("Student name: "+sname);
		System.out.println("Student id: "+smarks);
	}
}
