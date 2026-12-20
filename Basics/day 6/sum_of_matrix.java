package twod_array;

public class sum_of_matrix {

	public static void main(String[] args) {
		int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
		int n = arr.length;
		int sum=0;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				sum=sum+arr[i][j];
			}
		}
		System.out.print(sum);
	}
}
