package oopspackage;
interface Bike
{
	public void wheels();
}
interface BikeAcceleration
{
	public void bikeAcce();
}

class Yamaha implements Bike,BikeAcceleration
{

	@Override
	public void bikeAcce() {
		System.out.println("Bike acceleration");
		
	}

	@Override
	public void wheels() {
		System.out.println("Bike wheels");
		
	}
	
}
public class Interfacepgm {

	public static void main(String[] args) {
	 Yamaha ob=new Yamaha();
	 ob.bikeAcce();
	 ob.wheels();

	}

}
