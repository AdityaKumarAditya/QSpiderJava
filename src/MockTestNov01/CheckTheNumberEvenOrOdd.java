package MockTestNov01;

public class CheckTheNumberEvenOrOdd {

	public static void main(String[] args) 
	{
		int a = 23;
		String result = (a%2==0)? "Even" : "Odd";
		System.out.println(result);
		
		CheckAgain.class2();
	}

}

class CheckAgain
{
	public static void class2()
	{
	int b = 23;
	if(b%2 == 0)
	{
		System.out.println(+b+ " is even number");
	}
	else
	{
		System.out.println(+b+ " is odd number");
	}
}
}