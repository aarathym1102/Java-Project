package practiceprgrms;

import java.util.Scanner;

public class Armstrngpgm {

	public static void main(String[] args) {
		// Armstrong number
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	 int num=sc.nextInt();
	 int temp=num;
	 
	 int rem=0;
	 int sum=0;
	 
	 while(num>0)
	 {
		 rem=num%10;
		 sum=sum+rem*rem*rem;
		 num=num/10;
		 
	 }
	 if(sum==temp) {
		 System.out.println("Entered number is armstrong");
	 }
	 else {
		 System.out.println("Entered number is not armstrong");
	 }
	 sc.close();

	}

}
