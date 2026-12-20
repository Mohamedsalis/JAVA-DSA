
package twod_array;

public class matrix_equal {
    public static void main(String[] args) {
        int a[][] = {{2,2},{2,2},};
        int b[][] = {{2,2},{2,2}};
        boolean equal = true;
        if(a.length != b.length){
           equal = false;
        }
        else {
            for(int i=0; i<a.length; i++){
                for(int j=0; j<a[i].length; j++){
                    if(a[i][j] != b[i][j]){
                        equal = false;
                        break;
                    }
                }
            }
        }
        if(equal) {
            System.out.println("EQUAL");
        }
        else {
            System.out.println("NOT EQUAL");
        }
    }
}
