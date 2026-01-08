package myfirst.java;

import java.util.Scanner;

public class ControlSwitchCase {

	public static void main(String[] args) {
		
	//Design a Simple Calculator Using switch-case	
		
	/*Write a program that asks the user to enter two integers and a mathematical operator (+, -, *, /).
		Using a switch-case statement, perform the corresponding operation and display the result.
		If the user selects division and the second number is zero, the program should display an appropriate message 
		If the operator is invalid, the program should display an error message.*/

	  Scanner scanner = new Scanner(System.in);
	  
	  System.out.print("Enter the  first number: ");
	  int a = scanner.nextInt();
	  
	  System.out.print("Enter the  second number: ");
      int b = scanner.nextInt();
      
      System.out.println("Enter the operator (+, -, *, /): ");
	  char  operator = scanner.next().charAt(0);
		
	  switch(operator) {
      case '+':
    	  System.out.println("result: " + (a+b));  
    	  break;
       case '-':
    	  System.out.println("result: " + (a-b));  
    	  break;
       case '*':
    	  System.out.println("result: " + (a*b)); 
     	  break;
       case '/':
		if(b != 0 ) {
		System.out.println("Result: " + (a/b));
		}else {	
				System.out.println("Division by zero is not allowed.");
			}
			 break;
		default:
			System.out.println("Invalid operator");
		}
	}
//		Scanner reader=new Scanner(System.in);
//		System.out.println("Enter Month : " );
//		String str =reader.nextLine();
//		switch(str)
//		{
//		case "Winter":
//		      System.out.println("10,11,12");
//		      break;
//		case "Spring":
//			System.out.println("1,2,3");
//			  break;
//		case  "Summer":
//			System.out.println("4,5,6");
//			  break;
//		case  "Autumn":
//			System.out.println("7,8,9");
//			break;
//		default:
//	        System.out.println("Invalid month");	
//			
//		}
//		 }
//		
	
	
		//1 ---- Saturday
		//2------Sunday
		//3------Monday
		//Invalid day
//		Scanner reader=new Scanner(System.in);
//		System.out.println("Enter Number : ");
//		int num=reader.nextInt();
//	    switch(num) {
//	    case 1:
//	    	System.out.println("Saturday");
//	    	break;
//	    case 2:
//	    	System.out.println("Sunday");
//	    	break;
//	    case 3:
//	        System.out.println("Monday"); 	
//	        break;
//	    default:
//	    	 System.out.println("Invalid day");
//	    	 break;
//	      }
//	    }
}
