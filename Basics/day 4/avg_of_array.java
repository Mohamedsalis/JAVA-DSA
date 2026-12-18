package arrays;

public class avg_of_array {

	public static void main(String[] args) {
		int arr[]= {10,20,30,40,50};
		int n = arr.length;
		int sum=0;
		for(int i=0;i<n;i++) {
			sum=sum+arr[i];
		}
		int avg=sum/n;
		System.out.println(avg);
	}
}