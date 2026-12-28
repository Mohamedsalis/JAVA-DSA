package oops;
class student{
	int id;
	String name;
	student(int i,String n){
		id=i;
		name =n;
	}
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
}
public class parameterized_constructor{

	public static void main(String[] args) {
		student s1 = new student(101,"salis");
		student s2 = new student(102,"shiek");
		s1.display();
		s2.display();
		

	}

}
