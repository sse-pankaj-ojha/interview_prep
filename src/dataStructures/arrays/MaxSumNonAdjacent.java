package dataStructures.arrays;

public class MaxSumNonAdjacent {
    static void main() {
        int[] arr1 = {5, 5, 10, 100, 10, 5};
        System.out.println(findMaxSum(arr1)); // Output: 110

        int[] arr2 = {3, 2, 7, 10};
        System.out.println(findMaxSum(arr2)); // Output: 13

        int[] arr3 = {3, 2, 5, 10, 7};
        System.out.println(findMaxSum(arr3)); // Output: 15
    }

    private static int findMaxSum(int[] arr) {
        int incl = arr[0]; //including first ele
        int excl = 0; //not including

        for(int i =1;i<arr.length;i++){
            int newIncl  = excl + arr[i];
            int newExcl =  Math.max(incl, excl);

            incl = newIncl;
            excl = newExcl;
        }
        return Math.max(incl, excl);
    }
}
