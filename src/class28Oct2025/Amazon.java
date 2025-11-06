package class28Oct2025;

public class Amazon {

	//depending object
		String username;
		
		//dependent type variable
		User us;									//creating variable of User class
		PrimeUser ps;								// creating variable of PrimeUser class. 
		
		public Amazon(String username, User us, PrimeUser ps)
		{
			this.username=username;					//assigning data to user name variable. 
			this.us=us;								//assiging data to us variable which is of User class. this will assign all the values to User class variables. 
			this.ps=ps;								//same here as above. 
		}
		
		public void amazonusername()
		{
			System.out.println("amazon user name: "+username);
			
		}

	}


