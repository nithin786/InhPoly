package basics;
//final class Car
class Car
{
	final float pi=3.45f;
	//pi=24.3f;
	public final void runs() {
		System.out.println("car runs fast");

	}
}
class Honda extends Car {

//	public void runs() {
//		System.out.println("car runs fast");
//
//	}
}

public class LaunchInh10 
{

	public static void main(String[] args) 
	{
		Honda honda = new Honda();
		honda.runs();
	}

}
