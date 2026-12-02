package oopspackage;
class Member
{
	String name;
	int age;
 int phoneno;
	String address;
	int salary;
	
	
	public void printDetails()
	{
		System.out.println("name="+name);
		System.out.println("age= "+age);
		System.out.println("phoneno= "+phoneno );
		System.out.println("address="+address);
		System.out.println("salary="+salary);
	}
}
class Employee extends Member
{
	String Memberspecialization;
	
	public void  empMethod()
	{
		System.out.println("member spcialization="+Memberspecialization);
	}
	
}
class Manager extends Member
{
	String Department;
	public void managerDetails()
	{
		System.out.println("Department=  "+Department);
	}
}

public class HeirachichalTaskpgm {

	public static void main(String[] args) {
		Employee em=new Employee();
		em.name="Arathy";
		em.age=22;
		em.phoneno=987654321;
		em.address="abcxyz";
		em.salary=25000;
		em.Memberspecialization="abc";
		em.empMethod();
	    em.printDetails();
	    
	    
	    Manager ma=new Manager();
	    ma.name="Aami";
	    ma.age=24;
	    ma.Department="Tester";
	    ma.phoneno=908765432;
	    ma.address="nandhanam";
	    ma.salary=35000;
	    ma.managerDetails();
	    ma.printDetails();
	    	
	}

}
