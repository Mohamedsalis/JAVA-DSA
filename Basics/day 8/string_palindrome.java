package strings;
import java.util.*;
public class string_palindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		int n = s.length();
		String rev="";
		for(int i=n-1;i>=0;i--) {
			 rev += s.charAt(i);
		}
		if(s.equals(rev)){
			System.out.println("Pallindrome");
		}else {
			System.out.println("Not an palindrome");
		}
	}

}
