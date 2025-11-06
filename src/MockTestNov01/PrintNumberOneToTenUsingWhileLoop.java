package MockTestNov01;

import java.util.Scanner;

public class PrintNumberOneToTenUsingWhileLoop 
{

	public static void main(String[] args) 
	{
		System.out.println("Enter the value of the variable to print = ");
		Scanner sc = new Scanner (System.in);
		int a = sc.nextInt();
		
		System.out.println("Printing the number from 1 - 10: "+a);
		while(a<=10)
		{
			System.out.println("Number: "+a);
			a++;
			
		}
		sc.close();
	}
	
}
