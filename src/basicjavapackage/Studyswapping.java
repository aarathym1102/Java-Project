package basicjavapackage;

public class Studyswapping {

	public static void main(String[] args) {
		// with variable
		int a=2,b=22;
		int s=a;
		a=b;
		b=s;
		System.out.println("a= "+a);
		System.out.println("b= "+b);
		
		//Without variable
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("a= "+a);
		System.out.println("b= "+b);
		

	}

}
