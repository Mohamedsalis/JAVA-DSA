public class Main {
    public static void main(String[] args) {
        String s="abcabcbb";
        int max=0;
        for(int i=0;i<s.length();i++){
            String str="";
            for(int j=i;j<s.length();j++){
                char ch=s.charAt(j);
                if(str.contains(ch+"")){
                    break;
                }
                str=str+ch;
                if(str.length()>max){
                    max=str.length();
                }
            }
        }

        System.out.println(max);
    }
}