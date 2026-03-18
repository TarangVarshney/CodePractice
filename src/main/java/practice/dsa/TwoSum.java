package practice.dsa;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;
        int[] result = twoSum(arr, target);
    }

    private static int[] twoSum(int[] arr, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        int[] res = new int[2];
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(target-arr[i])){
                arr[0] = map.get(target-arr[i]);
                arr[1] = i;
                return arr;
            }else {
                map.put(arr[i],i);
            }
        }
        return arr;
    }
}
