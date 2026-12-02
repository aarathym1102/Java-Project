package stringfunctn;



public class Stringpgm {

	public static void main(String[] args) {
		// Sting methods
		String s="Hello";
		String s1="Aug batch";
		String s2="hello";
		
		System.out.println(s+s1);
		
		//concat()
	
		System.out.println(s.concat(s1));
		
		//equals()
		System.out.println(s.equals(s2));
		System.out.println(s.equalsIgnoreCase(s2));
		
		//toUpperCase()   &   toLoweCase()
		System.out.println(s2.toUpperCase());
		System.out.println(s.toLowerCase());
		
		//length()
		System.out.println(s.length());
		
		//contains()
		System.out.println(s1.contains(s));
		System.out.println(s1.contains("batch"));
		
		//trim()
		String s3="           hello";
		System.out.println(s3);
		System.out.println(s3.trim());
		
		//replace()
		String s4="Hello world";
		System.out.println(s4.replace("Hello","Hi"));
		
		//StartWith()  &   EndsWith()
		System.out.println(s4.startsWith("Hello"));
		System.out.println(s4.endsWith("world"));
		
		//toCharArray()
		char[]cArray=s4.toCharArray ();//H e l l o  w o r l d
		//for each loop
		for (char temp:cArray) //temp=H/temp=e,temp=l........
		{
			System.out.println(temp);
		}
			
		//split()
		String greet="Welcome to Luminar";
		String[]newgreet=greet.split(" "); // split using space
		for (String temp:newgreet) {
			System.out.println(temp);
		}

		
	}

}
