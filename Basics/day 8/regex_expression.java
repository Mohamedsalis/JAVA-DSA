package strings;
import java.util.regex.*;
public class regular_expression {

	public static void main(String[] args) {
		String s="Hello123";
		Pattern p = Pattern.compile("[0-9]+");
		Matcher m =p.matcher(s);
		if(m.find()) {
			System.out.println("Number Found "+m.group());
		}
	}

}

//	2 clss
// pattern-- search
// match--compare
