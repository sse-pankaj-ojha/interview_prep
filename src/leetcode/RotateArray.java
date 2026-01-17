package leetcode;

import java.util.Arrays;

public class RotateArray {
    static void main() {
        int[] arr= {1,2,3,4,5,6};
        int k =2;

        rotateArray(arr, k);
    }

    private static void rotateArray(int[] arr, int k) {
        int len = arr.length;
        k = k % len;

        //reverse the first k
        reverseArr(0, len-k-1, arr);
        System.out.println(Arrays.toString(arr));//4,3,2,1,5,6

        //reverse the last n-k
        reverseArr(len-k, len-1, arr);
        System.out.println(Arrays.toString(arr));//4,3,2,1,6,5

        //reverse the entire n
        reverseArr(0, len-1, arr);
        System.out.println(Arrays.toString(arr));
    }

    private static void reverseArr(int start, int end, int[] arr) {
       while(start < end){
           int temp = arr[start];
           arr[start] = arr[end];
           arr[end] = temp;
           start++;
           end --;
       }
    }


}