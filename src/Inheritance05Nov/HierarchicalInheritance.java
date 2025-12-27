package Inheritance05Nov;

public class HierarchicalInheritance {

	public static void main(String[] args) {
		
		
		Son1 s1= new Son1();
		s1.Bike();
		s1.car();
		s1.gold();
		s1.house();
		
		
		System.out.println("-----------------------------------------------");
		
		
		Son2 s2= new Son2();
		s2.farmHouse();
		s2.car();
		s2.gold();
		s2.house();
		
		System.out.println("-----------------------------------------------");

		Son3 s3= new Son3();
		s3.land();
		s3.car();
		s3.gold();
		s3.house();
	}
	
}
