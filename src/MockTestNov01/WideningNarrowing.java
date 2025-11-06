package MockTestNov01;

public class WideningNarrowing 
{
	    public static void main(String[] args) 
	    {
	    	//Widening
	    	int a = 10;
	        double b = a;  
	        System.out.println("Widening (int to double): " + b);

	        // Narrowing
	        double x = 10.75;
	        int y = (int) x; 
	        System.out.println("Narrowing (double to int): " + y);
	    }
	}
