package practice.dsa;

public class IsPlindron {
    public static void main(String[] args) {
        String str = "Madam, in Eden, I'm Adam";
        System.out.println(isPalindrome(str));
    }

    private static boolean isPalindrome(String s) {
        int end=s.length()-1;
        s = s.toLowerCase();
        int start =0;
        while(start<=end){
            if(!Character.isLetterOrDigit(s.charAt(start))){
                start++;
            }
            if(!Character.isLetterOrDigit(s.charAt(end))){
                end--;
            }
            if(start>=end){
                break;
            }
            if(s.charAt(start) == s.charAt(end)){
                end--;
                start++;
            } else {
                return false;
            }
        }
        return true;
    }
}
