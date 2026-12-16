package digit_extraction;
import java.util.Scanner;
public class oddeven_separate {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		System.out.println("Odd:");
		for(int i=1;i<=10;i++) {
			if(i%2!=0) {
			  System.out.print(i+" ");
			}
		}
		System.out.println();
		System.out.println("Even:");
		for(int i=1;i<=10;i++) {
			if(i%2==0) {
			  System.out.print(i+" ");
			}
		}
	}

}
