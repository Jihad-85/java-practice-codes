package methodeorfunction;

public class MethodeorFunction {
	
	public static void main(String[] args) {
		
		sayhello();
		int sum = getSum(50,50);
		System.out.println(sum);
		
	}
	
	static int getSum(int a,int b) {
		int sum = a+b;
		
		return sum;
	}
	
	static void sayhello() {
		System.out.println("Hi");
	}

}
