package test;

public class TestDeom {

	public static void main(String[] args) {
//		Doo d=new Doo();
//		A a=new A();
//		B b=new B(3);
//		a.show();
//		b.show();
		FlashBoom fb=new FlashBoom(3,6);
	}

}
class A{
	static int i=0;
	public void show(){
		System.out.println(i);
	}
}
class B extends A{
	static int i=0;
	B(int n){
		i=n;
	}
	public void show(){
		System.out.println(i);
	}
}
class Noo{
	
	static {
		System.out.println("父类静态块");
	}
	{
		System.out.println("父类构造块");
	}
	Noo(){
		System.out.println("父类构造函数");
	}
}
class Doo extends Noo{
	static {
		System.out.println("子类静态块");
	}
	 {
		System.out.println("子类构造块");
	}
	Doo(){
		System.out.println("子类构造函数");
	}
}