package MockTestNov01;

public class ProgramToConvertDataType 
{
	static int i;
    static double d =10.5;
    
	public static void main(String[] args) 
	{
		 i = (int) d;			//Narrowing
		 System.out.println("Value of variable d after converting to integer type is: "+i);
		

	}

}
