package strings;

public class toggle_2 {

	public static void main(String[] args) {
		String s ="SALiq";
		int n = s.length();
		String res="";
		for(int i=0;i<n;i++) {
			char ch = s.charAt(i);
			if(Character.isUpperCase(ch)) {
				res = res+Character.toLowerCase(ch);
			}else if(Character.isLowerCase(ch)) {
				res = res+Character.toUpperCase(ch);
			}else {
				res=res+ch;
			}
		}
		System.out.println(res);
		
	}

}
