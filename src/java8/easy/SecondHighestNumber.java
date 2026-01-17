package java8.easy;

import java.util.Comparator;
import java.util.List;

public class SecondHighestNumber {
    static void main() {
        List<Integer> numbers = List.of(10, 5, 8, 12, 15, 7, 6);

        long secondMax = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst().orElse(-1);
        System.out.println(secondMax);
    }
}
