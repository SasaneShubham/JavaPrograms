package UserDefinedConstructor;

public class ParametrizedConst {

	int num1;
	int num2;
	
	
	ParametrizedConst(int a, int b){
		
		num1=a;
		num2=b;
		
	}
	
	public void add() {
		
		System.out.println(num1+num2);
	}
	
	public void sub() {
		
		System.out.println(num1-num2);
	}
	
	public void mul() {
		
		System.out.println(num1* num2 );
	}
	
	public void div() {
		
		System.out.println(num1/num2 );
	}
	public static void main(String[] args) {
		
		ParametrizedConst cont=new ParametrizedConst(100,50);
		cont.add();
		cont.sub();
		cont.mul();
		cont.div();
		
		
	}
}
