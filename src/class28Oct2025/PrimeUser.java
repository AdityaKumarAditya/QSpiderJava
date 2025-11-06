package class28Oct2025;

public class PrimeUser {
	int pid;
	String pname;
	String ppassword;
	
	public PrimeUser(int pid, String pname, String ppassword)
	{
		this.pid=pid;
		this.pname=pname;
		this.ppassword=ppassword;
	}
	
	public void primeuserdetails()
	{
		System.out.println("Prime user id: "+pid);
		System.out.println("Prime user name: "+pname);
		System.out.println("Prime user password: "+ppassword);
	}


}
