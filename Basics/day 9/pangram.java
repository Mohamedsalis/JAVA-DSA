package strings;

public class panagram {

	public static void main(String[] args) {
		String s ="abcdefghijklmnopqrstuvwxyz";
		s=s.toLowerCase();
		boolean pangram = true;
		for(char ch='a';ch<='z';ch++) {
			if(s.indexOf(ch)==-1) {
				pangram=false;
				break;
			}
		}
		if(pangram) {
			System.out.println("pangram");
		}else {
			System.out.println("Not an pangram");
		}
	}

}
