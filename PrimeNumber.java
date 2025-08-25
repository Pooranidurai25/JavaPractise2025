package javapractise;

public class PrimeNumber {

	public static void main(String[] args) 
	{
		//prime number -num divisible by 1 and itself
		
		int n=13, count=0;
		
			
		for (int i = 1;i<=n ; i++) 
		{
			if (n%i==0)
				count= count+1;
			System.out.println(count);
		}
		if (count==2)
		{
			System.out.println(n + " is prime number");
		} 
		else 
		{
			System.out.println( n + " is not a prime number");
		}

	}

}
