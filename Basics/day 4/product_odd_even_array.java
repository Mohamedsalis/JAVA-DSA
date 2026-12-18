package arrays;
import java.util.Scanner;
public class product_of_array {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int arr[]= new int[5];
		int n = arr.length;
		int product=1;
		int count_even=0;
		int count_odd=0;
		
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
			product=product*arr[i];
			if(arr[i]%2==0) {
				count_even++;
			}else {
				count_odd++;
			}
		}
		System.out.println("PRODUCT:"+product);
		System.out.println("EVEN:"+count_even);
		System.out.println("ODD:"+count_odd);	
	}
}
