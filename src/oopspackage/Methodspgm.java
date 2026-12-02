package oopspackage;

public class Methodspgm {
	//Methods without return type & parameters
			public void add()
			{
		int a=10,b=20;
		int c= a+b;
		System.out.println(c);
				
			}
			
			//Method with return type and without parameters
			public int sub()
			{
				int a=20,b=10;
				int c=a-b;
				System.out.println(c);
				return c;
				
			}
			//Methods without return type & with parameters
			public void mutli(int a,int b)
			{
				int c=a*b;
				System.out.println(c);
			}
			//Methods with return type & with parameters
			public int divi(int a,int b)
			{
				int c=a/b;
				System.out.println(c);
				return c;
				
			}

	public static void main(String[] args) {
		Methodspgm ob=new Methodspgm();
		ob.add();
	    ob.sub();
		//System.out.println(ob.sub());
		
		ob.mutli(20,2);
		//System.out.println(ob.divi(4, 2));
		ob.divi(4,2);
	}
	

}
