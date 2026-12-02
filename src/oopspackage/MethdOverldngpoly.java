package oopspackage;

public class MethdOverldngpoly {
	public void add()
	{
		int a=10,b=5;
		int c=a+b;
		System.out.println(c);
	}
	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
	}
	public void add(int a,int b,int c)
	{
		int d=a+b+c;
		System.out.println(d);
	}
	public void add(double a,double b)
	{
		double c=a+b;
		System.out.println(c);
	}

	public static void main(String[] args) {
		MethdOverldngpoly ob=new MethdOverldngpoly();
		ob.add();
		ob.add(10, 20);
		ob.add(3, 4, 5);
		ob.add(1.12, 2.32);
		
	}

}
