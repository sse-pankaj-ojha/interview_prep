package leetcode;

import java.util.Arrays;
import java.util.Map;

public class MergeSortedArray {
    static void main() {
        int[] nums1 = {2,0};
        int[] nums2 = {1};
        int m = 1, n = 1;

        merge(nums1, m, nums2, n);
    }
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        if(n ==0) return;
        if(m==0) {
           System.arraycopy(nums2, 0, nums1, 0, n);
           return;
        }

        int idx1 =0, idx2 =0;
        while(idx1< m && idx2 <n){
            if(nums1[idx1] <= nums2[idx2]) idx1++;
            else {
                int temp =  nums1[idx1];
                nums1[idx1] = nums2[idx2];
                nums2[idx2] = temp;
                idx2++;
                idx1++;
            }
        }

        System.out.println(Arrays.toString(nums1));
        for(int i=0;i<n;i++){
            nums1[idx1++] = nums2[i];
        }

        System.out.println(Arrays.toString(nums1));
    }
}
