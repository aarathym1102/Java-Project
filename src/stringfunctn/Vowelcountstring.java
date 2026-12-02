package stringfunctn;

import java.util.Scanner;

public class Vowelcountstring {

	public static void main(String[] args) {
		// Vowelcount of string
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		
		String s=sc.next();
		
		char[]c=s.toCharArray();
		int vowelCount=0;
		
		for (char temp:c)
		{
			if (temp=='a'||temp=='e'||temp=='i'||temp=='o'||temp=='u')
			{
				vowelCount++;
			}
		}
		System.out.println("Total count of vowels entered in the string:"+vowelCount);
		sc.close();
		
		
		
		
	}

}
