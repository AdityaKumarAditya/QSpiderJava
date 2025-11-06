package class28Oct2025;

//depending object
public class College {
	int cid;
	String cname;
	String clocation;
	
	//dependent type variable initialization
	Student st;
	
	//creating constructor to initialization the value to variables.
	public College(int cid, String cname, String clocation, Student st) 
	{
		this.cid=cid;
		this.cname=cname;
		this.clocation=clocation;
		this.st=st;
	}

	//printing details here. 
	public void collegedetails()
	{
		System.out.println("College id: "+cid+" "+"College name: "+cname+" "+"College locaiton: "+clocation+" "+"Student details: "+st);
	}

}
