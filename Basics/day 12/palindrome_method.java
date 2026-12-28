package methods;

public class palindrome_methods{
	static int palindrome(int n ) {
		int temp=n;
		int rev=0;
		while(n>0) {
			int rem=n%10;
			rev=rev*10+rem;
			n=n/10;
		}
		if(temp==rev) {
			return 0;
		}else {
			return 1;
		}
	}
	public static void main(String[] args) {
		int result = palindrome(122221);
		System.out.println(result);//to print 1;
		if(result==0) {
			System.out.println("palindrome");
		}else {
			System.out.println("not an palindrome");
		}
	}
}
