//package basics;
//
//
//
//class Alpha
//{
//	int a,b;
//	Alpha()
//	{
//		System.out.println("Alpha zero param");
//		a=12;
//		b=32;
//	}
//	Alpha(int m, int n )
//	{
//		this();
//		System.out.println("Alpha two param");
//		a=m;
//		b=n;
//	}
//}
//class Beta extends Alpha
//{
//	int x,y;
//	Beta()
//	{
//		
//		System.out.println("Beta zero param");
//		x=53;
//		y=52;
//	}
//	Beta(int m, int n)
//	{
//		super(m,n);
//		System.out.println("Beta two param");
//		x=m;
//		y=n;
//
//	}
//	void dis() 
//	{
//		System.out.println("a is : " + a);
//		System.out.println("b is : " + b);
//		System.out.println("x is : " + x);
//		System.out.println("y is : " + y);
//
//	}
//}
//
//
//
//public class LaunchInh5 
//{
//
//	public static void main(String[] args) 
//	{
//		Beta beta = new Beta(765,9485);
//		beta.dis();
//	}
//
//}
