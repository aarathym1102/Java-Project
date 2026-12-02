package basicjavapackage;

public class Swappingnumberpgm {

	public static void main(String[] args) {
		// swapping with variables
		int a=40,b=30;
		int c=a;
		a=b;
		b=c;
	
		System.out.println(" value of a= "+a);
		System.out.println(" value of b= "+b);
		
		//without variables
		
	    a=a+b;
	    b=a-b;
	    a=a-b;
	    System.out.println(" value of a= "+a);
	    System.out.println("value of b= "+b);
	    	
		
	}

}
