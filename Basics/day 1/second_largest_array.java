package arrays;

public class second_largest {

	public static void main(String[] args) {
		int arr[] = {10,20,30,40,50};
		int n = arr.length;
		int max=0;
		int second=0;
		for(int i=0;i<n;i++) {
			if(arr[i]>max) {
				second=max;
				max=arr[i];
			}else if (arr[i]>second) {
				second = arr[i];
			}
		}
		System.out.println(second);
	}
}