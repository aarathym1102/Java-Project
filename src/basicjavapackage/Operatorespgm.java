package basicjavapackage;

public class Operatorespgm {

	public static void main(String[] args) {
		// operators
		//Arithmetic operators....+,-,*,/,%
		
		int a=40,b=20;
		System.out.println("Value of a+b= "+(a+b));//40+20
		System.out.println("Value of a-b= "+(a-b));
		System.out.println("Value of a*b= "+(a*b));
		System.out.println("Value of a/b= "+(a/b));
		System.out.println("Value of a%b= "+(a%b));

		
		//Relational operators...==,>=,<=,>,<,!=
		
		System.out.println("Value of a==b: "+(a==b));//false
		System.out.println("Value of a>b: "+(a>b));
		System.out.println("Value of a<b: "+(a<b));
		System.out.println("Value of a>=b:" +(a>=b));
		System.out.println("Value of a<=b: "+(a<=b));
		System.out.println("Value of a!=b: "+(a!=b));
		
		//Assignment operators
		System.out.println("Value of a+=b :"+(a+=b));//a=a+b a=60
		System.out.println("Value of a-=b :"+(a-=b));//a=a-b a=20
		System.out.println("Value of a*=b :"+(a*=b));//a=a*b a=800
		System.out.println("Value of a/=b :"+(a/=b));//a=a/b a=40
		
		//logical operators:&&,||,!
		String userName="Abc";
		String passWord="Abc123";
		System.out.println(userName=="Abcd" && passWord=="Abc123" );
		System.out.println(userName=="Abcd" || passWord=="Abc123");
		System.out.println(!(userName=="Abcd"));
		
		//Unary operators:++...increment by 1,--....decrement by 1
		int x=10;
		System.out.println(x++); // post increment
		System.out.println(x);
		System.out.println(x--); //post decrement
		System.out.println(x);
		 
		System.out.println(++x); //pre increment
		System.out.println(--x ); //pre decrement
		
		//Ternary operator 
		//Variable name=condition?"expression1":"Expression2"";
		int c1=10,c2=20;
		 String s=c1>c2?"c1 is greater":"c2 is grester";
		System.out.println(s);

	}
	

}
