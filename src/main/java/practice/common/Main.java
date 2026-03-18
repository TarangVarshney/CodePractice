package practice.common;

public class Main {
    public static void main(String[] args) {

        int[] nums = {3,4,5,1,2};

        int min = Integer.MAX_VALUE;
        int left =0;
        int right = nums.length-1;
        while(left < right){
            int mid = (right+left)/2;
            if(nums[left] < nums[mid]){
                min = Math.min(nums[left], min);
                left = mid+1;
            } else {
                min = Math.min(min, nums[min]);
                right = mid-1;
            }
        }
        System.out.print("Minuimun in rotated sorted array is "+min);

    }
}