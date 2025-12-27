package UserDefinedConstructor;

public class Demo1 {

	int num1;
	int num2;
	
	
	Demo1(){
		
		num1=33;
		num2=22;
		
	}
	
	public void add() {
		
		System.out.println(num1+num2);
	}
	
	public void sub() {
		
		System.out.println(num1-num2);
	}
	
	public static void main(String[] args) {
		
		Demo1 dem=new Demo1();
		dem.add();
		dem.sub();
		
		Demo2 d=new Demo2();
		d.mul();
		d.div();
	
	}
}
