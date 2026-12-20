package twod_array;
import java.util.Scanner;
public class change_col {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int r =sc.nextInt();
		int c=sc.nextInt();
		int arr[][] = new int[r][c];
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		int x =sc.nextInt();
		int y = sc.nextInt();
		for(int i=0;i<r;i++) {
			int tem=arr[i][x-1];
			arr[i][x-1]=arr[i][y-1];
			arr[i][y-1]=tem;
		}
		 for(int i=0;i<r;i++) {
	            for(int j=0;j<c;j++) {
	                System.out.print(arr[i][j] + " ");
	            }
	            System.out.println();
	        }
	}

}
