package stringfunctn;

import java.util.Scanner;

public class Palindromestringpgm {

	public static void main(String[] args) {
		// Palindrome
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter a String");
		String s=sc.nextLine();
		int length=s.length();
		String rev="";
		
		for(int i= length-1;i>=0;i--)
		{
			rev=rev+ s.charAt(i);
		}
		if(s.equals(rev))
		{
			System.out.println("Entered string is palindrome");
		}
		else
		{
		System.out.println("Entered string is not palindrome");
		}
		sc.close();

	}

}
