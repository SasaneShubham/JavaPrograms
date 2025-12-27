package DefaultConstructor;

public class Sample1 {

	//	Sample1(){
	//		default constructor
	//		
	//	}



	public void add() {


		int a=33;
		int b=23;
		System.out.println("add="+(a+b));
	}
	public void sub() {


		int a=33;
		int b=23;
		System.out.println("sub="+(a-b));
	}

	public static void main(String[] args) {

		Sample1 sam=new Sample1();
		sam.add();
		sam.sub();

		Sample2 sam2=new Sample2();
		sam2.diifclass();
		
	}
}
