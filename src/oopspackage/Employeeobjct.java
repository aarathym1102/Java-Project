package oopspackage;

public class Employeeobjct {
	int empId;
	String empName;
	String empDesgn;
	
	public void printDetails()
	{
		System.out.println("Employee name= "+empName);
		System.out.println("Employee id= "+empId);
		System.out.println("Employee designation= "+empDesgn);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employeeobjct emp1 = new Employeeobjct();
		emp1.empId=101;
		emp1.empName="Arathy";
		emp1.empDesgn="Tester";
		emp1.printDetails();
		
		Employeeobjct emp2=new Employeeobjct();
		emp2.empId=102;
		emp2.empName="Aami";
		emp2.empDesgn="Developer";
		emp2.printDetails();
	}

}
