package dataStructures.arrays;

import java.util.Arrays;

public class Median {
    static void main() {
        int[] n1 = new int[]{1,2};
        int[] n2 = new int[]{3,4};

        double median = findMedianSortedArrays(n1, n2);
        System.out.println(median);
    }

    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int idx1 = 0;
        int idx2 = 0;

        int[] merged = new int[nums1.length + nums2.length];
        int idx3 =0;

        while(idx1 < nums1.length && idx2 < nums2.length) {
           if(nums1[idx1] < nums2[idx2]){
               merged[idx3] = nums1[idx1];
               idx3++;
               idx1++;
           }else{
                merged[idx3] = nums2[idx2];
                idx3++;
                idx2++;
           }
        }
        while(idx1 < nums1.length){
            merged[idx3] = nums1[idx1];
            idx3++;
            idx1++;
        }
        while(idx2 < nums2.length) {
            merged[idx3] = nums2[idx2];
            idx3++;
            idx2++;
        }

        if(merged.length %2 == 1){
           return merged[merged.length/2];
        }

        return (merged[merged.length/2] + merged[(merged.length/2) -1]) /2.0;
    }
}
