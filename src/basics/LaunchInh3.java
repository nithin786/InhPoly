package basics;

class Alpha
{
	Alpha()
	{
		System.out.println("Alpha Constructor");

	}
}
class Beta extends Alpha
{
	Beta()
	{
		System.out.println("Beta Constructor");

	}
}
//class Alpha
//{
//	void disp() {
//		System.out.println("disp method in alpha class ");
//
//	}
//	void show() {
//		System.out.println("show method in alpha class");
//
//	}
//}
//class Beta extends Alpha
//{
//	void show() {
//		System.out.println("show method overridden in beta class");
//
//	}
//	void beta() {
//		System.out.println("Specialed method");
//
//	}
//}
public class LaunchInh3
{

	public static void main(String[] args) 
	{
		Alpha alpha = new Beta(); //up casting
//		alpha.disp();
//		alpha.show();
//		((Beta) alpha).beta();//down casting
	}

}
