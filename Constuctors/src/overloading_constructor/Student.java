package overloading_constructor;

public class Student {
     
	String name;
	String gender;
	int phone;
	
	Student(){
		System.out.println("Hello ");
	}
	
	Student(String name,String gender){
		this.name = name;
		this.gender = gender;
	}
	
	Student(String name, int phone){
		this.name = name;
		this.phone = phone;
		
	}
	
    Student(String name,String gender,int phone){
		this.name = name;
		this.gender = gender;
		this.phone = phone;
		
	}
    
    void displayinfo() {
    	System.out.println("Name: " + name);
    	System.out.println("gender: " + gender);
    	System.out.println("Phone: " + phone);
    }
	
}
