package leetcode;

import java.util.Arrays;

public class MoveZero {
    static void main() {
        int[] nums= {1, 0, 2, 3, 4, 0, 0, 0, 4, 5, 1};
        
        moveZeros(nums);
    }

    private static void moveZeros(int[] nums) {
        int j= -1;
        for(int i =0;i<nums.length;i++){
            if(nums[i] == 0){
                j = i;
                break;
            }
        }

        if(j == -1) return;

        for(int i = j+1; i<nums.length;i++){
            if(nums[i] != 0) {
                swap(nums, i, j);
                j++;
            }
        }
        System.out.println(Arrays.toString(nums));
    }

    static void swap(int[] nums, int start, int end){
        int temp =nums[start];
        nums[start] = nums[end];
        nums[end] = temp;
    }
}
