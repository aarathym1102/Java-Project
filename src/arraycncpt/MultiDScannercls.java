package arraycncpt;

import java.util.Scanner;

public class MultiDScannercls {

	public static void main(String[] args) {
		// Multi dimesnsional array scanner class
		Scanner sc=new Scanner(System.in);
		int[][]marks=new int[3][4];
		System.out.println("Enter marks");
		
		
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<4;j++)
			{
				marks[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<3;i++) {
			for(int j=0;j<4;j++)
			{
				System.out.println(marks[i][j]);
			}
		}
		sc.close();

	}

}
