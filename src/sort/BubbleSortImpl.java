package sort;

import java.util.Arrays;

public class BubbleSortImpl {
    static void main() {
        int[] arr = {11, 5, 63, 15, 56, 66, 18};
        int n = arr.length;

        for (int i = n - 1; i >= 1; i--) {
            for (int j = 0; j < i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
