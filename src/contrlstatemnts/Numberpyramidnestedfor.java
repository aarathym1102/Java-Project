package contrlstatemnts;

public class Numberpyramidnestedfor {

	public static void main(String[] args) {
		// numbr pyramid
		int num=1;
	
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(num+" ");
				num++;
				
			}
			System.out.println();
		}

	}

}
