package practiceprgrms;

import java.util.Scanner;

public class Readsetofinteger {

	public static void main(String[] args) {
		// TO read set of integers
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number: ");
		 int n=sc.nextInt();
		 
		 int evensum=0;
		 int oddsum=0;
		 for(int i=1;i<=n;i++)
		 {
			 if (i%2==0)
			 {
				 evensum=evensum+i;
			 }
			 else
			 {
				 oddsum=oddsum+i;
			 }
				 
		 }
		 System.out.println("Even sum= "+evensum);
		 System.out.println("Odd sum= "+oddsum);
			 
		 sc.close();


	}

}
