package digit_extraction;

public class digit_with_space {

	public static void main(String[] args) {
		int n = 12345;
		int rem =0;
		int rev=0;
		while(n>0) {
			rem=n%10;
			rev=rev*10+rem;
			n=n/10;
		}
		int r = rev;
		while(r>0) {
			rem=r%10;
			System.out.print("  "+rem);
			r=r/10;
		}
	}
}
