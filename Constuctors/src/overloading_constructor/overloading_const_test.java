package overloading_constructor;

public class overloading_const_test {
	
    public static void main(String[] args) {
    	
    	Student st1 = new Student();
    	Student st2 = new Student("Jihad", "Male");
    	Student st3 = new Student("Jihadul", 180000000);
    	Student st4 = new Student("Jihadul Islam","Male",170000000);
    	st2.displayinfo();
    	st3.displayinfo();
    	st4.displayinfo();
    	
    	
    }
}
