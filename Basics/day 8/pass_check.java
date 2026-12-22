package strings;
import java.util.regex.*;
import java.util.Scanner;
public class password_right_ {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER PASS:");
		String pass = sc.nextLine();
		if(pass.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#!%^&*])[a-zA-Z0-9@#!%^&*]{8,}")) {
			System.out.println("valid");
		}else {
			System.out.println("invalid");
		}
	}
}
