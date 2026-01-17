package leetcode.DutchNationalFlagAlso;

import java.util.Arrays;

public class SortingZerosOnesTwos {
    static void main() {
        int[] arr = {1,0,2,1,0};

        sortZeroOneTwo(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static void sortZeroOneTwo(int[] arr) {
        int low=0, mid =0;
        int high = arr.length -1;

        while(mid <= high){
            if(arr[mid] ==0){
                swap(arr, low, mid);
                mid++;
                low++;
            }
            else if(arr[mid] == 1){
                mid++;
            }
            else{
                swap(arr, mid, high);
                high--;
            }
        }
    }

    static void swap(int[] arr, int start, int end){
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
    }
}
