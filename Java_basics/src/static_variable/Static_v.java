package static_variable;

class Student{
	String name;
	int id;
	static String uni = "Daffodl";
	
	Student(String name,int id){
		this.name = name;
		this.id = id;
	}
	
	void dis_info() {
		System.out.println("name: " + name);
		System.out.println("id: " + id);
		System.out.println("University name: " + uni);
	}
}


public class Static_v {
    public static void main(String[] args) {
    	
    Student st1 = new Student("Jihadul", 122);
    Student st2 = new Student("Akash",155);
    	
    	st1.dis_info();
    	st2.dis_info();
    	
    }
}
