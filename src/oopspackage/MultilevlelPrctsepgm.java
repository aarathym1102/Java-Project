package oopspackage;
class BasicAnimal
{
	public void eatMethod()
	{
		System.out.println("Basic animal eat");
	}
	public void sleepMethod()
	{
		System.out.println("Basic animal sleep");
	}
}
class Monkey extends BasicAnimal
{
	public void jumpMethod()
	{
		System.out.println("Monkey jump");
	}
	public void biteMethods()
	{
		System.out.println("Monkey jump");
		
	}
}
class Human extends Monkey
{
	public void speakMethod()
	{
		System.out.println("Human speak");
	}
	
}

public class MultilevlelPrctsepgm {

	public static void main(String[] args) {
		Human ob=new Human();
		ob.biteMethods();
		ob.jumpMethod();
		ob.speakMethod();
		ob.eatMethod();
		ob.sleepMethod();
		

	}

}
