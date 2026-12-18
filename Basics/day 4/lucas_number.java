package number_seies;
import java.util.Scanner;

public class lucas_number {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("ENTER NUMBE SERIES :");
		int n = sc.nextInt();
		int first=2;
		int second =1;
		int temp;
		for(int i=1;i<=n;i++){
			System.out.print(first+" ");
			temp=first+second;
			first=second;
			second=temp;
		}
	}
}
