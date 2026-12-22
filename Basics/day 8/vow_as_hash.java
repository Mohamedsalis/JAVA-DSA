package strings;

public class string_dollar {

	public static void main(String[] args) {
		String s = "Hello";
		int n = s.length()
;		String result ="";
		for(int i=0;i<n;i++) {
			char ch = s.charAt(i);
			if(ch=='a'||ch=='A'||ch=='e'||ch=='E'||ch=='i'||ch=='I'||ch=='o'||ch=='O'||ch=='u'||ch=='U') {
				result=result+"$";
			}
			else {
				result=result+ch;
			}
		}
		System.out.println(result);

	}
}
