package methodeorfunction;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		while(true) {
		
		System.out.println("Enter your numbers: ");
		double x = input.nextDouble();
		double y = input.nextDouble();
		System.out.println("Enter a operator: ");
		String sy = input.next();
		
		boolean valid = true;
		
		double result = 0;
		
		switch(sy) {
		
		case "+":
			result = add(x,y);
		    break;
		case "-":
			result = subtract(x,y);
			break;
		case "*":
			result = multiply(x,y);
		    break;
		case "/":
			result = divide(x,y);
		    break;
		default:
            System.out.println("Invalid operator!");
            valid = false;
            
		}
		
        if (valid) {
            System.out.println("Result = " + result);
		}
     
   
	  }
		
  }
	
	

	static double add(double a,double b) {
			
	    double x = a + b;
     
	    return x;
	
	    }
	
	static double subtract(double a,double b) {
		
		double x = a - b;
	     
		return x;
		
		}
	
	static double multiply(double a,double b) {
		
		double x = a * b;
	     
		return x;
		
		}
	
	static double divide(double a,double b) {
		
		double x = a / b;
	     
		return x;
		
		}
 }
