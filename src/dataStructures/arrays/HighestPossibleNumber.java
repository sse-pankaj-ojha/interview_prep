package dataStructures.arrays;

import java.util.Arrays;
import java.util.stream.Collectors;

public class HighestPossibleNumber {
    static void main() {
        int[] arr = {1, 34, 3, 98, 9, 76, 45, 4};

        String[] strArr = Arrays.stream(arr)
                .mapToObj(String::valueOf)
                .toArray(String[]::new);

        String collect = Arrays.stream(strArr)
                .sorted((a, b) -> (b + a).compareTo(a + b))
                .collect(Collectors.joining(""));

        System.out.println(collect);
    }
}
/*
Given a numeric array, re-arrange the elements to form the highest possible value.
 */