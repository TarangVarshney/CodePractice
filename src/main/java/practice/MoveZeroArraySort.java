package practice;

import java.util.Arrays;

public class MoveZeroArraySort {

    public static void main(String[] args) {
        int[] arr = {5,0,1,0,3,0,-1,8,0,2};
        moveZerosAndSor(arr);
    }

    static void moveZerosAndSor(int[] arr){
        int j=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] !=0){
                arr[j] = arr[i];
                j++;
            }
        }
        int count =j;
        while(j<arr.length){
            arr[j] = 0;
            j++;
        }

        Arrays.sort(arr,0,count);
        for(int i:arr){
            System.out.print(i +" " );
        }
    }
}
