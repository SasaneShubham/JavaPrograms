package Polymorphism;

public class MethodOverriding {

	public static void main(String[] args) {
		
		Father f=new Father();
		f.home();
		f.money();
		f.gold();
		
		
		System.out.println("____________________");
		
		
		Son s=new Son();
		s.gold();
		s.home();
		s.money();
	}
}
