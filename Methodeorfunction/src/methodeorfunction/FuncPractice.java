package methodeorfunction;

import java.util.Scanner;

public class FuncPractice {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		say();
		System.out.println("Enter a number: ");
		int x = input.nextInt();
		oddorEven(x);
	
		
	}
	
	
	static void say() {
		System.out.println("Hello I am from inside a function");
	}
	
	static void oddorEven(int a) {
		if (a%2 == 0) {
			System.out.println("Even");
		}
		else {
			System.out.println("Odd");
		}
	}

}
