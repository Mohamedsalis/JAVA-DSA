
package twod_array;

import java.util.Scanner;

public class sparse{

    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c = sc.nextInt();
        int arr[][] = new int[r][c];
        int zero = 0;
        int nonzero = 0;
        for(int i=0;i<r;i++) {
            for(int j=0;j<c;j++) {
                arr[i][j] = sc.nextInt();
                if(arr[i][j] == 0) {
                    zero++;
                }
                else {
                    nonzero++;
                }
            }
        }
        if(zero > nonzero) {
            System.out.println("Sparse Matrix");
        }
        else {
            System.out.println("Not Sparse Matrix");
        }
    }
}
