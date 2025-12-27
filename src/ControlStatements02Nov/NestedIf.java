
package ControlStatements02Nov;

public class NestedIf {

	public static void main(String[] args) {
		
		int PEP=459;
		int MEM=756;
		
		if(PEP>=400) {
			
			System.out.println("Eligible for MEM");
			
			if(MEM>=650) {
				
				System.out.println("Pass MEM Exams");
			}
			
			else {
				
				System.out.println("Fail");
			}
			
		}
		else {
			
			System.out.println("Not eligible for MEM");
		}
	}
}
