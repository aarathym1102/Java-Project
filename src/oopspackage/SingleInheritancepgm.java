package oopspackage;
class Parent{
	int age;
	
	public void famName()
	{
		System.out.println("Familyname");
	}
}
class Child extends Parent
{
	public void  insta()
	{
		System.out.println("insta profile");
	}
}

public class SingleInheritancepgm {

	public static void main(String[] args) {
		Child ob=new Child();
		ob.insta();
		ob.famName();

	}

}
