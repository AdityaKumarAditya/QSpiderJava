package class28Oct2025;

//dependent object
public class User {
	int uid;
	String uname;
	String password;
	
	//construction to initialize the values.
	public User(int uid, String uname, String password) {
		this.uid=uid;
		this.password=password;
		this.uname=uname;
	}
	
	//method to print the user details. 
	public void userdetails()
	{
		System.out.println("User id: "+uid);
		System.out.println("User name: "+uname);
		System.out.println("User password: "+password);
	}
}

