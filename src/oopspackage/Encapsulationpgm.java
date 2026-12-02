package oopspackage;

public class Encapsulationpgm {
	private int stdId;
	private String stdName;
	private int stAge;
	

	public int getStdId() {
		System.out.println(stdId);
		return stdId;
	}


	public void setStdId(int stdId) {
		this.stdId = stdId;
	}


	public String getStdName() {
		System.out.println(stdName);
		return stdName;
	}


	public void setStdName(String stdName) {
		this.stdName = stdName;
	}


	public int getStAge() {
		System.out.println(stAge);
		return stAge;
	}


	public void setStAge(int stAge) {
		this.stAge = stAge;
	}


	public static void main(String[] args) {
		
		Encapsulationpgm ob=new Encapsulationpgm();
		ob.setStdId(101);
		ob.getStdId();
		
		ob.setStdName("Akhi");
		ob.getStdName();
		
		ob.setStAge(30);
		ob.getStAge();
		

	}

}
