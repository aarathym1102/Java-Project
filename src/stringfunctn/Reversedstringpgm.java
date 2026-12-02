package stringfunctn;

import java.util.Scanner;

public class Reversedstringpgm {

	public static void main(String[] args) {
		//Reversed stirng
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String s=sc.nextLine();
		int length =s.length();
		String rev="";
		for(int i=length-1;i>=0;i--)
		{
			rev=rev+s.charAt(i);
		}
		System.out.println("Reversed string= "+rev);
		sc.close();

	}

}
