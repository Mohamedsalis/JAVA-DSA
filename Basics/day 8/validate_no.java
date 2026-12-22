package strings;
import java.util.regex.*;
import java.util.Scanner;
public class validate_mobile_no {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER NO:");
		String no = sc.nextLine();
		if(no.matches("[0-9]{10}")) {
			System.out.println("valid");
		}else {
			System.out.println("invalid");
		}

	}

}
