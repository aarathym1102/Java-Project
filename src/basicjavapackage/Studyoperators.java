package basicjavapackage;



public class Studyoperators {

	public static void main(String[] args) {
		// Arithmetic operator
		int a=10,b=2;
		System.out.println("value of a+b= "+(a+b));
		System.out.println("value a-b= "+(a-b));
		System.out.println("value of a*b= "+(a*b));
		System.out.println("value of a/b= "+(a/b));
		System.out.println("value of a%b= "+(a%b));
		
		//Relational operator
		System.out.println("value of a==b: "+(a==b));
		System.out.println("value of a>b: "+(a>b));
		System.out.println("value of a<b: "+(a<b));
		System.out.println("value of a>=b: "+(a>=b));
		System.out.println("value of a<=b: "+(a<=b));
		System.out.println("value of a!=b: "+(a!=b));
		
		//Assignment operator
		System.out.println("value of a+=b: "+(a+=b));
		System.out.println("value of a-=b: "+(a-=b));
		System.out.println("value of a*=b: "+(a*=b));
		System.out.println("value of a/=b: "+(a/=b));
		
		//Logical operator
		String userName="Arathy";
		String passWord="Abc123";
		System.out.println(userName=="Aami" && passWord=="Abc123");
		System.out.println(userName=="Arathy"|| passWord=="Abcd213");
		System.out.println(userName=="Arathy" && passWord=="Abc123");
		System.out.println(!(userName== "Arathy"));
		System.out.println(!(passWord=="Abc123"));
		
		//Unary operator
		int m=22;
		System.out.println(m++);
		System.out.println(m);
        System.out.println(m--);
        System.out.println(m);
        
        System.out.println(--m);
        System.out.println(++m);
        
        //ternary operator
        int p=30,q=23;
        String x=p>q?"p is greater than q":" q is greater than p";
        System.out.println(x);
        		
	}


}
