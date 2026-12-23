package string;

public class removebrackers {

	public static void main(String[] args) {
		String s="(a+b)*{c-d}";
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			
			if( ch!='(' && ch!= ')' && ch!='{' && ch!= '}' ){
				result=result+ch;
			}
		}
		System.out.println(result);

	}

}