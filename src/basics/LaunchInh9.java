package basics;
abstract class  Aeroplane{
	public abstract void fly() ;
	
	public abstract void takeOff(); 
	
}
class Cargoplane extends Aeroplane
{
	public void fly() 
	{
		System.out.println("Cargoplane flies high");

	}
	public void takeOff() 
	{
		System.out.println("Cargoplane taking off");

	}
}
class Fighterplane extends Aeroplane
{
	public void fly() 
	{
		System.out.println("Fighterplaneflies high");

	}
	public void takeOff()
	{
		System.out.println("Fighterplanetaking off");

	}
}
class Passengerplane extends Aeroplane
{
	public void fly() 
	{
		System.out.println("Passengerplane flies high");

	}
	public void takeOff() 
	{
		System.out.println("Passengerplane taking off");

	}
	
}
class Airport{
	public void permit(Aeroplane ref) {
		ref.fly(); // 1:M ==> polymorphism
		ref.takeOff();
	}
}
public class LaunchInh9 
{

	public static void main(String[] args) 
	{
		Cargoplane cargoplane =new Cargoplane();
		Fighterplane fighterplane = new Fighterplane();
		Passengerplane passengerplane = new Passengerplane();
		Airport airport = new Airport();
		
//		cargoplane.fly();
//		cargoplane.takeOff();
//		
//		fighterplane.fly();
//		fighterplane.takeOff();
//		
//		passengerplane.fly();
//		passengerplane.takeOff();
		
		airport.permit(passengerplane);
		airport.permit(cargoplane);
		airport.permit(fighterplane);
		

	}

}
