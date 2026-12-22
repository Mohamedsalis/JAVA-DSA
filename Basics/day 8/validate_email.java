package strings;
import java.util.regex.*;
import java.util.Scanner;
public class validate_email {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("ENTER Email:");
		String mail = sc.nextLine();
		if(mail.matches("[a-z0-9._%+-]+@[a-z0-9]+\\.[a-z]{2,}")) {
			System.out.println("valid");
		}else {
			System.out.println("invalid");
		}

	}
}
