package oops;
class Main{
    String colour = "blue";
    int speed = 0;
    void accelerate() {
        speed = speed + 20;
    }
    void brake() {
        speed = 0;
    }
    void display() {
        System.out.println(colour);
        System.out.println(speed);
    }
}
public class car_classs {
    public static void main(String[] args) {
        Main c1 = new Main();
        c1.display();
        c1.accelerate();
        c1.display();
    }
}