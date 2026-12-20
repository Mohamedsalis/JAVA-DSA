package twod_array;

public class sum_of_diagonal{

	public static void main(String[] args) {
		int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
		int n = arr.length;
		int sum=0;
		for(int i=0;i<n;i++) {
				sum=sum+arr[i][n-1-i];
			}
		System.out.println(sum);
		System.out.println(n);
		
		}
	}
