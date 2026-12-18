package arrays;

public class second_third_smallest {

	public static void main(String[] args) {
		int arr[] = {10,20,30,40,50};
		int n = arr.length;
		int min= Integer.MAX_VALUE;
		int second= Integer.MAX_VALUE;
		int third= Integer.MAX_VALUE;
		int fourth= Integer.MAX_VALUE;
		for(int i=0;i<n;i++) {
			if(arr[i]<min) {
				fourth=third;
				third=second;
				second=min;
				min=arr[i];
			}else if (arr[i]<second) {
				fourth=third;
				third = second;
				second = arr[i];
			}else if (arr[i]<third) {
				fourth=third;
				third= arr[i];
			}else if (arr[i]<fourth) {
				fourth = arr[i];
			}
			
		}
		System.out.println(min);
		System.out.println(second);
		System.out.println(third);
		System.out.println(fourth);
	}
}