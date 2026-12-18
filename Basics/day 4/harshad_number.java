package number_seies;

public class harshad_number {

	public static void main(String[] args) {
		int n = 18;
		int sum =0;
		int rem=0;
		System.out.println(n);
		while(n>0) {
			rem=n%10;
			sum=sum+rem;
			n=n/10;
		}
		if(n%sum==0) {
			System.out.println("HARSHAD NUMBER ");
		}else {
			System.out.println("NOT AN HARSHAD NUMBER ");
		}
	}

}
