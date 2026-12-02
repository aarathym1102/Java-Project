package contrlstatemnts;

public class Nestedifpgm {

	public static void main(String[] args) {
		// nested if
		int age =15,weight=45;
		if(age>=18) //15>18
		{
	
		if(weight>=50)
		{
			System.out.println("Eligible");
		}
		else
		{
			System.out.println("Not eligible");
		}
		}
		else
		{
			System.out.println("Not eligible age is less than 18");
		}
		}
	}


