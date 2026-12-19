package arrays;

public class remove_duplicates {

	public static void main(String[] args) {
		int arr[] = {10,10,20,30,30,40,50,50};
		int n = arr.length;
		for(int i=0;i<n-1;i++) {
				if(arr[i]!=arr[i+1]) {
					System.out.print(arr[i]+" ");
				}	
		}
		System.out.print(arr[n-1]);
	}
	}
	
