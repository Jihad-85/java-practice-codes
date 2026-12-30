package java_oop;

class Student {
   
	String name;
	String gender;
	int phone;
	
	void setinformation(String n,String g,int ph) {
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

