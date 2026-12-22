package strings;

public class toggle_string {
    public static void main(String[] args) {
        String s = "HeLLo WoRLd";
        String result = "";
        for (int i =0;i<s.length();i++) {
            char ch = s.charAt(i);

            if (ch >='a' && ch <='z') {
                result = result + (char)(ch - 32);
            }
            else if (ch>='A'&&ch<= 'Z') {
                result = result + (char)(ch + 32);
            }
            else {
                result = result + ch;
            }
        }
        System.out.println(result);
    }
}