package practice.dsa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    public static void main(String[] args) {
        int[] nums = {-2,0,0,2,2};
        List<List<Integer>> result = threeSum(nums);
        System.out.println(result);

    }
    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();

        for(int i=0;i<nums.length;i++){
            if(nums[i]>0) break;
            if(i>0 && nums[i] == nums[i-1]) continue;
            int r=nums.length-1;
            int l =i+1;
            while(l<r){
                int sum = nums[i]+nums[l]+nums[r];
                if(sum > 0){
                    r--;
                }else if(sum < 0){
                    l++;
                } else {
                    res.add(Arrays.asList(nums[i],nums[l], nums[r]));
                    r--;
                    l++;
                }
            }
        }
        return res;
    }
}
