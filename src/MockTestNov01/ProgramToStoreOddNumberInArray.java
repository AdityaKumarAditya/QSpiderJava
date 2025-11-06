package MockTestNov01;

public class ProgramToStoreOddNumberInArray 
{

	public static void main(String[] args) 
	{
		int a[] = new int[5];
		int j = 0;
				
		for(int i = 0; i<=10; i++)
		{
			if (i%2 != 0)
			{
				a[j]= i;
				j++;
			}
		}
		System.out.println("Odd numbers:");
		for (int x : a)
		{
			System.out.println(x);
		}
		

	}

}
