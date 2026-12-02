package practiceprgrms;

import java.util.Scanner;

public class Countofnmnbrs {

	public static void main(String[] args) {
		// Count of positive ,negative and zeros
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter  numbers");
		
		int positive=0,negative=0,zero=0;
		
		for(int i=1;i<=5;i++)
		{
			int num=sc.nextInt();
			if(num>0)
			{
				positive++;
			}
			else if(num<0)
			{
				negative++;
			}
			else
			{
				zero++;
			}
		}
		System.out.println("Positive numbers :"+positive);
		System.out.println("Negative numbers :"+negative);
		System.out.println("Zeros :"+zero);
		
		sc.close();
	
		
		
		
	}

}
