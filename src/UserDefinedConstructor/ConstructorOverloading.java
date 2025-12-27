package UserDefinedConstructor;

public class ConstructorOverloading {

	int num1;
	int num2;
	
	ConstructorOverloading(){
		
		num1=900;
		num2=30;
		
	}
	
	ConstructorOverloading(int a, int b){
		
		num1=a;
		num2=b;
	}
	
	public void add() {
		
      System.out.println(num1+num2);
	}
	
	public void sub() {
		
		System.out.println(num1-num2);
	}
	
	public void div() {
		
		System.out.println(num1/num2);
	}
	
	public static void main(String[] args) {
		
		ConstructorOverloading cont=new ConstructorOverloading();
		cont.add();
		cont.sub();
		cont.div();
		cont.add();
		System.out.println("_______________________________________");
		
		ConstructorOverloading cont1=new ConstructorOverloading(500,50);
		cont1.add();
		cont1.sub();
		cont1.div();
		cont1.add();
	}
}
