package practice.dsa;

public class MinimumWindowSubstring {
    public static void main(String[] args) {
        System.out.print(minWindow("OUZODYXAZV", "XYZ"));

    }

    public static String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";

        int[] need = new int[128]; // ASCII
        int[] have = new int[128];
        int needLength = 0;

        // Count required characters
        for (char c : t.toCharArray()) {
            if (need[c - 'A'] == 0) needLength++;
            need[c-'A']++;
        }

        int haveLength = 0;
        int l = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;
        for (int r = 0; r < s.length(); r++) {
            char rChar = s.charAt(r);

            // Include character
            if (need[rChar-'A'] > 0) {
                have[rChar-'A']++;
                if (have[rChar-'A'] == need[rChar-'A']) {
                    haveLength++;
                }
            }

            // Valid window → try shrinking
            while (haveLength == needLength) {
                if (r - l + 1 < minLen) {
                    minLen = r - l + 1;
                    start = l;
                }

                char lChar = s.charAt(l);
                if (need[lChar-'A'] > 0) {
                    have[lChar-'A']--;
                    if (have[lChar-'A'] < need[lChar-'A']) {
                        haveLength--;
                    }
                }
                l++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}
