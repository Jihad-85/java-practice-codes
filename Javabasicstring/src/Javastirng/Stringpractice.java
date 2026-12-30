package Javastirng;

public class Stringpractice {

	 public static void main(String[] args) {
		 
		 String st = "Hi, I am good.";
		 
		 String st2 = new String("What about You Bangladesh?");
		 
		 System.out.println(st + " " + st2);
		 
		 int l = st2.length();
		 
		 System.out.println(l);
		 
		 System.out.println(st.toUpperCase());
		 System.out.println(st2.toLowerCase());
		 
		 System.out.println(st.charAt(4));
		 
		 String st1 = "hi";
		 String st3 = "hi";
		 
		 if(st1.equals(st3)) {
			 System.out.println("Equal");
		 }
		 else {
			 System.out.println("Not equal");
		 }
		 
		 
		 
		 
	 }	
	
}
