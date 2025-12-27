package UserDefinedConstructor;

public class Demo2 {

	int num1;
	int num2;
	
	Demo2(){
		
		num1=22;
		num2=66;
	}
	public void mul() {
		
		System.out.println(num1*num2);
	}
	public void div() {
		
		System.out.println(num2/num1);
	}
}
