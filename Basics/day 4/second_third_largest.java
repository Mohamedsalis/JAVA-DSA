package arrays;

public class second_third_largest {

	public static void main(String[] args) {
		int arr[] = {10,20,30,40,50};
		int n = arr.length;
		int max=0;
		int second=0;
		int third=0;
		int fourth=0;
		for(int i=0;i<n;i++) {
			if(arr[i]>max) {
				fourth=third;
				third=second;
				second=max;
				max=arr[i];
			}else if (arr[i]>second) {
				fourth=third;
				third = second;
				second = arr[i];
			}else if (arr[i]>third) {
				fourth=third;
				third= arr[i];
			}else if (arr[i]>fourth) {
				fourth = arr[i];
			}
			
		}
		System.out.println(max);
		System.out.println(second);
		System.out.println(third);
		System.out.println(fourth);
	}
}