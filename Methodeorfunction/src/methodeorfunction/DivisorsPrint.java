package methodeorfunction;

import java.util.Scanner;

public class DivisorsPrint {
	
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter a number: ");
		int x = input.nextInt();
		divisors(x);
		
		input.close();
	}
	
	

	static void divisors(int a) {
		
		for(int i = 1;i <= a ;i++) {
			
		if (a%i == 0) {
			System.out.println(i);
		   }
	
		}
	
	}
}
