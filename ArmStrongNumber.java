package javapractise;

public class ArmStrongNumber {

	public static void main(String[] args)
	{
		// Armstrong number is cube of digits and sum of the cube of digits
		// 153= 1+8+27
		// (1*1*1)+(5*5*5)+(3*3*3)=153
		int armstrong= 153, arm=0, remainder;
		int orgNum=armstrong;
		
		while(armstrong>0)
		{
			remainder= armstrong%10;
			
			System.out.println("remainder "+ remainder);
			arm= arm+(remainder*remainder*remainder);
			System.out.println("arm "+ arm);
			armstrong= armstrong/10;
			System.out.println("armstrong "+ armstrong);
			
		}
		if (arm==orgNum) 
		{
			System.out.println("it is an armstrong number");
		}
		else {
			System.out.println("it is not an armstrong number");
		}	
		
		
		
	}

}
