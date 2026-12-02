package arraycncpt;

import java.util.Scanner;

public class Numericcalarrayscanner {

	public static void main(String[] args) {
		// Numerical array
		
		Scanner sc=new Scanner(System.in);
		int[]marks=new int[5];
		System.out.println("enter  values");
		for (int i=0;i<=4;i++) 
			
		{
			marks[i]=sc.nextInt();
			
		}
		for (int i=0;i<=4;i++)
		{
			System.out.println(marks[i]);
		}
		sc.close();
			
		
	

	}

}
