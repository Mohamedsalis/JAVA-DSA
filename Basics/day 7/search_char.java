package strings;

public class Search_char {

	public static void main(String[] args) {
		String s = "Hello";
		int n =s.length();
		char ch = 'e';
		boolean found = false;
		for(int i=0;i<n;i++) {
		 if(s.charAt(i)==ch) {
			 found = true;
			 break;
		 }
		}
		 if(found==true) {
			 System.out.println("YES");
		 }else {
			 System.out.println("NO");
		 }

	}

}
