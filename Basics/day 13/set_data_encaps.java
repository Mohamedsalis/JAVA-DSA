package oops;

class student3{
	private int rollno;
	private String name;
	public void setData(int r,String n) {
		rollno=r;
		name=n;
	}
	public void display() {
		System.out.println("Roll No:"+rollno);
		System.out.println("Name:"+name);
	}
}
public class set_data {
	public static void main(String[] args) {
		student3 s = new student3();
		s.setData(101,"Saliq");
		s.display();
	}

}