package practice.dsa;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicates {
    public static void main(String[] args) {
        int[] num = {1,2,3,12,13,14,12};
        System.out.println(hasDuplicates(num));
    }

    private static boolean hasDuplicates(int[] num) {
        Set<Integer> set = new HashSet<>();
        for (int i : num) {
            if (!set.add(i)) {
                return true;
            }
        }
        return false;
    }
}
