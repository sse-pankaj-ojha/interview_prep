package leetcode;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//https://leetcode.com/problems/top-k-frequent-elements/description/
public class FrequentNumbers {
    static void main() {
        int[] nums = {1,1,1,2,2,3};
        int k = 2;

        int[] res = topKFrequent(nums, k);
        System.out.println(Arrays.toString(res));

    }

    public static int[] topKFrequent(int[] nums, int k) {
        List<Map.Entry<Integer, Long>> list = Arrays.stream(nums).boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed())
                .limit(k)
                .toList();

        int idx = 0;
        int[] result = new int[k];
        for (Map.Entry<Integer, Long> entry : list) {
            result[idx++] = entry.getKey();
        }
        return result;

    }
}
