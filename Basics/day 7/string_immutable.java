package strings;

public class string_immutable {

	public static void main(String[] args) {
		String s="programming";
		System.out.println(s.indexOf("ram"));
		

		String s1 = new String("SALIQ");
		String s2 = new String("SALIQ");
		
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));

	}
}
