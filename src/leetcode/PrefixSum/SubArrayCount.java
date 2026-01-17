package leetcode.PrefixSum;

import java.util.HashMap;
import java.util.Map;

public class SubArrayCount {
    static void main(String[] args) {
        int[] arr = {1,2,3,4, -1};
        int k = 3;
        int count = countSubArrayWithSum(arr, k);
        System.out.println("Number of subarrays with sum " + k + ": " + count);
    }

    private static int countSubArrayWithSum(int[] arr, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int prefixSum = 0, count = 0;
        map.put(0, 1); // base case

        for (int num : arr) {
            prefixSum += num;
            int remove = prefixSum - k;
            if(map.containsKey(remove))
                count += map.get(remove);

            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1); // update map
        }

        return count;
    }
}
