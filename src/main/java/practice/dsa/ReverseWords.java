package practice.dsa;

public class ReverseWords {
    public static void main(String[] args) {
        String str = "  Hello   World from OpenAI  ";
        System.out.println(reverseStr(str));
    }
    static String reverseStr(String s) {
        StringBuilder sb = new StringBuilder();
        int start = s.length()-1;

        while(start>=0){
            while(start >=0 && s.charAt(start) == ' '){
                start--;
            }
            if(start <0) break;
            int end = start;
            while(start >=0 && s.charAt(start) != ' '){
                start--;
            }
            if(sb.isEmpty()){
                sb.append(s, start+1, end+1);
            } else {
                sb.append(" ");
                sb.append(s, start+1, end+1);
            }
        }

    return sb.toString();
    }
}
