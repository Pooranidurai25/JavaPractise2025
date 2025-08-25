package javapractise;

public class Factorial{

	public static void main(String[] args)
	{
		// Factorial is product of all positive integers to the number n
		// 3!= 3*2*1= 6
		
		int f=7;
		int result=1;
		for (int i = 1; i <=f; i++)
		{
			result= i*result;
		}
		System.out.println("factorial of f "+ result);
				
			}

		
	}


