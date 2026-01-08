package myfirst.java;

import java.util.Scanner;

public class LoopsEample {

	public static void main(String[] args) {
		Scanner reader=new Scanner(System.in);
		
		System.out.println("Enter Avg : ");
		float avg=reader.nextFloat();
		
		if (0<=avg  && avg<10)
		{
			System.out.println("Low");
		}
		else if (10<=avg && avg<17) {
			
			System.out.println("Average GPA");
		}
		else if(17<=avg && avg<=20)
		{
			System.out.println("Good");
		}
		else if (avg<0 || avg>20) {
			System.out.println("Error");
		}
		
		
		
		
		
//		System.out.println("Enter Number : ");
//		int num1 = reader.nextInt();
//		
//		System.out.println("Enter Number : ");
//		int num2 = reader.nextInt();
//		
//		if(num2!=0) {
//		float res=(float)num1/num2;
//	    System.out.println(res);
//	    }
//		else {
//			System.out.println("Error");
//		}
//		
		
		
		
//		if(num2!=0) {
//			float res=(float)num1/num2;
//		    System.out.println(res);
//		}

		
	}

}
