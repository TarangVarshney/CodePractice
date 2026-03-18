package practice.dsa;

import java.util.Deque;

public class LongestSubString {
    public static void main(String[] args) {
        String input = "pwwkew";
        int length = lengthOfLongestSubstring(input);
        System.out.println("Length of longest substring without repeating characters: " + length);
    }

    private static int lengthOfLongestSubstring(String input) {
        Deque<Character> sb = new java.util.ArrayDeque<>();
        int maxLength = 0;
        for(int i= 0;i<input.length();i++){
            if(sb.peek() != null && sb.contains(input.charAt(i))){
                sb.removeFirst();
                sb.add(input.charAt(i));
            } else {
                sb.add(input.charAt(i));
                maxLength = sb.size();
            }
        }
        return maxLength;
    }
}
