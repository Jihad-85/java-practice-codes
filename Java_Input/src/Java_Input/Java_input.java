package Java_Input;

import java.util.Scanner;



public class Java_input {
    public static void main(String[] args) {
    	Scanner input = new Scanner(System.in);
    	
    	
    	System.out.println("Enter a value :");
        double x = input.nextDouble();
    	
         System.out.println("X = " + x);
         input.nextLine();
         
     	System.out.println("Enter any: ");
        String s = input.nextLine();
        
        System.out.println("s = " + s);
    	
    	input.close();
    	
    }
}
