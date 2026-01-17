package java8.intermediate.a;

import java.util.List;
import java.util.stream.Collectors;

public class NumberPartitions {
    static void main() {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0))
                .forEach((key, value) -> {
                    System.out.println(key ? "Even Numbers:" : "Odd Numbers:");
                    value.forEach(System.out::println);
                });
    }
}
