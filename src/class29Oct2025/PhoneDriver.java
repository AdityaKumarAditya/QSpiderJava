package class29Oct2025;

//driver class
public class PhoneDriver {

	public static void main(String[] args) 
	{
		Phone p = new Phone("iPhone", 80000.99);
		p.phonedetails();
		p.helpermethod();		//This method contains the object of battery. calling this method first because battery	 object if present in this method. 
		p.bt.batterydetails();
	}

}


//dependent object
class Battery
{
	int  batterynum;
	String batterytype;
	
	public Battery(int batterynum, String batterytype) 
	{
		this.batterynum= batterynum;
		this.batterytype=batterytype;
	}
	
	public void batterydetails()
	{
		System.out.println("Battery details: "+batterynum+ " "+"And Battery type is: "+batterytype);
	}
}

//depending object
class Phone
{
	String brand;
	double price;
	Battery bt;
	
	public Phone (String brand, double price)
	{
		this.brand=brand;
		this.price=price;
		
	}
	public void phonedetails()
	{
		System.out.println("Brand :" +brand+ " "+"And Price of phone: "+price);
	}

	//Helper method
	public void helpermethod()
		{
			bt = new Battery(1234, "XZY"); 		//used the reference variable defined above and passing the parameter in the constructor call. 
		}
}





