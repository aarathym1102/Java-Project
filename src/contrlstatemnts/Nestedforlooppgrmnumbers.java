package contrlstatemnts;

public abstract class Nestedforlooppgrmnumbers {

	public static void main(String[] args) {
		// Numbers nested for loop
		
		for(int i=1;i<=4;i++)
		{
			for (int j=1;j<=i;j++)
			{
				System.out.print(j);
			}
			System.out.println();
		}

	}

}
