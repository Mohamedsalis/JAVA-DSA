package strings;

public class string_dollar_replace {
    public static void main(String[] args) {
        String s = "Hello";
        String result = s.replaceAll("[aeiouAEIOU]", "\\$");
        System.out.println(result);
    }
}