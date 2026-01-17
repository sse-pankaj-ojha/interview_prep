package sort;

import java.util.Arrays;

public class SelectionSortImpl {
    static void main() {
        int[] arr = {11,5,63,15,56,66,18};
        int n = arr.length;
        for(int i =0;i<=n-2;i++){
            int min = i;
            for(int j = i; j<= n-1;j++){
                if(arr[j] < arr[min]){
                    min  = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }

        System.out.println(Arrays.toString(arr));
    }
}
