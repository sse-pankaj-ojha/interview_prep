package leetcode;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//https://leetcode.com/problems/unique-number-of-occurrences/description/
public class UniqueOccurrence {
    static void main() {
        int[] arr = {1, 2, 2, 3, 4, 4, 4, 5};

        boolean res = getUniqueOccurrences(arr);
        System.out.println("All occurrences are unique: " + res);
    }

    private static boolean getUniqueOccurrences(int[] arr) {
        Map<Integer, Long> collect = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return new HashSet<>(collect.values())
                .size() == collect.size();
    }
}
