package oopspackage;

public class Areapgmmethod {
	//Without returntype & without parameters area of circle
	public void areaofCircle()
	{
		int r=2;
		double areacrcl=3.14*r*r;
		System.out.println(areacrcl);
		
	}
	//With returntype & without parameters of square
	public int areaofsquare()
	{
		int a=3;
		int areasqre=a*a;
		System.out.println(areasqre);
		return areasqre;	
	}
	//Without return type & with parameters of rectangle
	public void areaofrectangle( int l,int b)
	{
		int arearctngl=l*b;
		System.out.println(arearctngl);
	}
	//With return type & parametes of triangle
	public double areaoftriangle(int b,int h)
	{
		double areaoftrngl=0.5*b*h	;
		System.out.println(areaoftrngl);
		return areaoftrngl;
		
			
	}
	public static void main(String[] args) {
		Areapgmmethod ar=new Areapgmmethod();
		ar.areaofCircle();
		ar.areaofsquare();
	    ar.areaofrectangle(4, 3);
	    ar.areaoftriangle(5,4);
		

	}

}
