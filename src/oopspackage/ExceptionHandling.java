package oopspackage;

public class ExceptionHandling {

	public static void main(String[] args) {
		
	try{
		int a=10,b=0;
		int c=a/b;
		System.out.println(c);
		}
	catch(Exception e)
	{
		System.out.println(e.getMessage());
	}
	System.out.println("Hello");
	
	try
	{
		String s =null;
		int slength=s.length();
	}
	catch(Exception e1)
	{
		System.out.println(e1.getMessage());
	}
	try {
		int ar[]=new int [2];
		ar[0]=10;
		ar[1]=20;
		ar[2]=30;
	}
	catch(Exception e2)
	{
		System.out.println(e2.getMessage());
		System.out.println("hi");
	}
	   
	}

}
