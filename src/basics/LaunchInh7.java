package basics;
//
//
class Animal
{
	static int age;
	
	static void disp() {
		System.out.println("Animal static method");

	}
	void show() {
		System.out.println("Show of Animal");

	}
}
class Deer extends Animal
{
	static void disp() {
		System.out.println("Deer static method");

	}
	void show() {
		System.out.println("Show of Deer");

	}
}
public class LaunchInh7 
{
//
	public static void main(String[] args) 
	{
//		Deer deer = new Deer();
//		deer.disp();
//		deer.show();
		Animal animal = new Deer();
		animal.disp();
		((Deer)(animal)).disp();
//		
	}

}
