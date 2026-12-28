package methods;

public class odd_or_even {
	static String odd_even(int n ) {
		if(n%2==0) {
			return "even";
		}else {
			return "odd";
		}
	}

	public static void main(String[] args) {
		String result = odd_even(35);
		System.out.println(result);
	}
}
