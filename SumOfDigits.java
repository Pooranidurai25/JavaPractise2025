package javapractise;

public class SumOfDigits {

	public static void main(String[] args)
	
	{
		int num=21, sum=0;
		while(num>0)
		{
			int remainder=num%10;
			System.out.println("remiander is "+ remainder);
			sum=sum+remainder;
			System.out.println("sum is "+ sum);
			
			int quotient = num/10;
			num =quotient;
			System.out.println("quotient is "+ quotient);
		}
		
		System.out.println(sum);
			
		

	}

}
