package practice.dsa;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TopKFrequentElements {
    //can be done using min heap or maxheap with the help of PriorityQueue
    public static void main(String[] args) {
        int[] nums = {1,1,1,2,2,3,2};
        int k = 2;
        topKFrequent(nums, k);
    }
    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num,0)+1);
        }

        List<Integer>[] arr = new List[nums.length+1];

        for(int key : map.keySet()){
            if(arr[map.get(key)] == null){
                arr[map.get(key)] = new ArrayList<>();
            }
            arr[map.get(key)].add(key);
        }

        List<Integer> temp = new ArrayList<>();
        for(int i = arr.length-1;i>=0;i--){
            if(arr[i] != null) {
                temp.addAll(arr[i]);
            }
        }
    return temp.stream().limit(k).mapToInt(Integer::intValue).toArray();
    }
}

