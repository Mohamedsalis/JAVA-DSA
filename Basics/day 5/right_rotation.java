package arrays;

public class right_rotation {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int n = arr.length;
		int k=2;
		for(int i=0;i<k;i++) {
			int last=arr[n-1];
			for(int j =n-1;j>0;j--) {
				arr[j]=arr[j-1];
			}
			arr[0]=last;
		}
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
	}
}
