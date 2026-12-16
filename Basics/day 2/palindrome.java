package digit_extraction;

public class palindrome {

	public static void main(String[] args) {
						int n = 1221;
						int temp=n;
						int rev = 0;
						int rem=0;
						
						while(n!=0) {
							rem=n%10;
							rev=rev*10+rem;
							n=n/10;
						}
						if(temp==rev) {
							System.out.println("palindrome");
						}
						else {
							System.out.println("Not an palindrome");
							
						}
					}
	}
