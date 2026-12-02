package practiceprgrms;

import java.util.Scanner;

public class Avgpgm {

	public static void main(String[] args) {
		// Average
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 10 numbers");
		
		 
		 int sum=0;
		 for(int i=1;i<=10;i++) {
			 int num = sc.nextInt();
			 sum=sum+num;
			 
			  }
		 double average=sum/10.0;
		 System.out.println("Average= "+average);
		 sc.close();
		
		

	}

}
