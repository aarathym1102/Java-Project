package practiceprgrms;

import java.util.Scanner;

public class Reversenmbr {

	public static void main(String[] args) {
		// Reverse a nmbr
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		 int n=sc.nextInt();
		 
		 int rem=0;
		 int rev=0;
		 while(n>0)
		 {
			 rem=n%10;
			 rev=rev*10+rem;
			 n=n/10;
		 }
		 System.out.println("Reversed number= "+rev);
		 sc.close();

	}

}
