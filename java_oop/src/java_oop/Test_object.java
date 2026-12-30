package java_oop;

public class Test_object {
	 public static void main(String[] args) {
			
			Student st = new Student();
			Student st1 = new Student();
			
			
			st.setinformation("Jihad","male",170555555);
			st.showinformation();
			
			
			st1.name = "Akash";
			st1.gender = "male";
			st1.phone = 195000000;
			
		    st1.showinformation();
			
			
			
		}
}
