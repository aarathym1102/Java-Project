package practiceprgrms;

import java.util.Scanner;
public class Fibonaccipgm {
	public static void main(String[] args) {
		// Fibonacci numbers
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter a number");
		
		int num=sc.nextInt();
		int a=0,b=1,i=1;
		
		while(i<=num)
		{
			System.out.println(a+" ");
			int c=a+b;
			a=b;
			b=c;
			i++;
		}
		sc.close();
	}
}
