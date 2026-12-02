package contrlstatemnts;

import java.util.Scanner;

public class Reverseanmbr {

	public static void main(String[] args) {
		// Reversing a number
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter a number");
		 int num=sc.nextInt(); //num=678
		 
		 
		 
		 int rev=0;
		 int rem=0;
		 
		 while(num>0) //678  67  6 0
		 {
			 rem=num%10; //678%10=8   67%10=7    6%10=6
			 rev=rev*10+rem; //0+8=8  80+7=87  870+6=876
			 num=num/10;     //678/10=67 67/10=60  6/10=0
			 
		 }
		 System.out.println("Reversed number= "+rev);
		 sc.close();

	}

}
