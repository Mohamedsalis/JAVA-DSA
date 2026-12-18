package number_seies;

public class strong_number {

	public static void main(String[] args) {
		int n = 145;
		int temp=n;
		int rem=0;
		int sum=0;
		while(n>0) {
			int fact=1;
			rem=n%10;
			for(int i=1;i<=rem;i++) {
			fact=fact*i;	
			}
			sum=sum+fact;
			n=n/10;	
		}
		System.out.println(sum);
		if(temp==sum) {
			System.out.println("STRONG NUMBER ");
		}else {
			System.out.println("NOT AN STRONG NUMBER ");
		}

	}
}
