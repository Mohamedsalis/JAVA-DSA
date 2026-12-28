package methods;

public class reverse_method {
	static int reverse(int n ) {
		int rev=0;
		while(n>0) {
			int rem = n%10;
			rev = rev*10+rem;
			n=n/10;
		}
		return rev;
	}
	public static void main(String[] args) {
		int result = reverse(1234);
		System.out.println(result);
	}
}
