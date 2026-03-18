package practice.common;

public class CountPalindormString {

    public static void main(String[] args) {
        String s = "aba";
        System.out.print(countPalindorm(s));
    }

    private static int countPalindorm(String s) {
        int count = 0;

        for(int i =0;i<s.length();i++){
            count  += helperMethod(s, i, i);
            count  += helperMethod(s, i, i+1);
        }
        return count;
    }

    private static int helperMethod(String s, int left, int right) {
        int count = 0;
        while(left >=0 && right<s.length() && s.charAt(left) == s.charAt(right)){
            count++;
            left--;
            right++;
        }
        return count;
    }
}
