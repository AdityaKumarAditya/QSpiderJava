package class28Oct2025;

public class AmazonDriver {
//driver class
	public static void main(String[] args) 
	{
		//creating an object of depending object and passing value in parameter. new is used to pass multiple parameters from different class. 
		Amazon a = new Amazon("XZY", new User(2, "abc", "****"), new PrimeUser(1, "Adi", "****"));
		a.amazonusername();
		a.us.userdetails();
		a.ps.primeuserdetails();
		
	}

}
