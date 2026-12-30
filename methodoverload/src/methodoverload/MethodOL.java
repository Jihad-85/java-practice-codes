
package methodoverload;

import java.lang.Math; 

public class MethodOL {
		
		
		 void sum(int a,int b)
		 {
			 System.out.println (Math.max(a,b));
		 }
		  void sum(int a,int b, int c)
		 {
			 System.out.println(Math.max(Math.max(a,b),c));
		 }
		
	     void sum(double a, double b)
		 {
	    	 System.out.println (Math.max(a,b));
		 }
		 
		 
		 
		 public static void main(String args[]){
			 
		 MethodOL obj= new MethodOL();
		 
		 
		 obj.sum(20,10);
		 obj.sum(50,10,30);
		 obj.sum(30.5,10.5);
		 
		 }

	
}
