package strings;
import java.util.regex.*;
public class remove_spl_chr {
	public static void main(String[] args) {
		String s ="Hello@123#java";
		String result = s.replaceAll("[^a-zA-Z0-9]"," ");
		System.out.println(result);
	}
}
//^==not;
