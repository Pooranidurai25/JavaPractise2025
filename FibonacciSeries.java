package javapractise;

public class FibonacciSeries {

	public static void main(String[] args) 
	{
	
		int n=5, firstN =0, secondN=1,nextN=0;
		
		for(int i=1;i<=n;i++)
		{ 
			
			System.out.println("firstN "+ firstN);
			System.out.println("secondN " + secondN);
			nextN=firstN+secondN;
			firstN=secondN;
			secondN=nextN;
			System.out.println(nextN);}
	}

}
