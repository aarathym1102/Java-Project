package contrlstatemnts;

import java.util.Scanner;

public class Whileloopscannerclsarmstrng {

	public static void main(String[] args) {
		// scanner class Armstrong
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		 int n=sc.nextInt();
		 int temp=n;
		 
		 int sum=0;
		 int rem;
		 while(n>0)
		 {
			 rem=n%10;
			 sum=sum+rem*rem*rem;
			 n=n/10;
		 }
		 if(temp==sum)
		 {
			 System.out.println("Entered number is armstrong");
		 }
		 else
		 {
			 System.out.println("Not an armstrong number");
		 }
		 
		 sc.close();

	}

}
