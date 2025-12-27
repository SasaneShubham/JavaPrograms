package ControlStatements02Nov;

public class Else_IF {

	public static void main(String[] args) {

		int marks=25;

		if(marks>=75 & marks<=85) {

			System.out.println("Destinction");
		}
		else if(marks>=65 & marks<=75) {

			System.out.println("First Class");
		}
		else if(marks>=55 & marks<=65) {

			System.out.println("Second Class");
		}
		else if(marks>=45 & marks<=55) {

			System.out.println("Third Class");
			
		}
		else  {

			System.out.println("Fail");
			
		}
	}
}
