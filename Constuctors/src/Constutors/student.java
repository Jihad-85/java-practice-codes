package Constutors;

class Student {
   
	String name;
	String gender;
	int phone;
	
	Student(){
		System.out.println("Hello ");
	}
	
    Student(String n,String g,int ph) {
		name = n;
		gender = g;
		phone = ph;
		
	}
	
	void showinformation() {
		System.out.println("Name: " + name);
		System.out.println("Gender: " + gender);
		System.out.println("Phone: " + phone);
	}
}

