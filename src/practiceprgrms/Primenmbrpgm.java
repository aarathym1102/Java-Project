package practiceprgrms;

import java.util.Scanner;

public class Primenmbrpgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner (System.in);
		System.out.println("enter a number");
		int num=sc.nextInt();
		
		int count=0;
		for(int i=1;i<=num;i++)
		{
			if (num%i==0)
			{
				count++;
			}
		}
		if(count==2)
		{
			System.out.println("Entered number is prime");
		}
		else
		{
		System.out.println("Entered number is not prime ");
		}
		sc.close();
		
		

	}

}
