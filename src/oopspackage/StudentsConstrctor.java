package oopspackage;

public class StudentsConstrctor {

	int stdId;
	String stdName;
	String stdQuali;
	
	public StudentsConstrctor(int stdid,String stdname,String stdquali)
	{
		this.stdId=stdid;
		this.stdName=stdname;
		this.stdQuali=stdquali;
	}
	public void displayDtls()
	{
		System.out.println("Studentid= "+stdId);
		System.out.println("Studentname= "+stdName);
		System.out.println("Studentquali= "+stdQuali);
	}
	public static void main(String[] args) {
		StudentsConstrctor std1=new StudentsConstrctor(101,"Arathy","Bvoc");
		StudentsConstrctor std2=new StudentsConstrctor(102,"Aami","Bca");
		std1.displayDtls();
		std2.displayDtls();

	}

}
