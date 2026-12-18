package digit_extraction;

public class split_ph_no {

    public static void main(String[] args) {

        long n = 9876543210L;

        long first = n / 10000000;
        long last = n % 10000;
        long middle = (n/10000) % 1000;

        System.out.println(first + "-" + middle + "-" + last);
    }
}