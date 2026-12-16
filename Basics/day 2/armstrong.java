package digit_extraction;

public class armstrong_number {

	public static void main(String[] args) {
		int n =153;
		int x=n;
		int sum=0;
		int rem=0;
		int temp=n;
		int count =0;
		while(temp>0) {
			count++;
			temp=temp/10;
		}
		while(n>0) {
			rem=n%10;
			sum=sum+(int)Math.pow(rem, count);
			n=n/10;
		}
		if(x==sum) {
			System.out.println("Armstrong number ");
		}
		else {
			System.out.println("Not an Armstrong number ");
		}

	}

}