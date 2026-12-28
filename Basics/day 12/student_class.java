package oops;

class student1 {
    int id;
    String name;
}

public class student_class {
    public static void main(String[] args) {
        student1 s1 = new student1();
        student1 s2 = new student1();
        s1.id = 101;
        s2.id = 102;
        s1.name = "salis";
        s2.name = "salis";
        System.out.println(s1 == s2);
    }
}