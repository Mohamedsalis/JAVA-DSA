package arrays;

public class count_above_50 {

	public static void main(String[] args) {
	    int marks[] = {85, 67, 92, 45, 78, 30, 25};
        int count = 0;
        for(int i = 0; i < marks.length; i++) {
            if(marks[i] > 50) {
                count++;
            }
        }
        System.out.println("Students above 50: " + count);
	}

}
