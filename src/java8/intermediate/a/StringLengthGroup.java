package java8.intermediate.a;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StringLengthGroup {
    static void main() {
        List<String> strings = List.of("apple", "banana", "pear", "kiwi", "grape", "melon", "fig", "plum");

        Map<Integer, List<String>> collect = strings.stream()
                .collect(Collectors.groupingBy(String::length));

        System.out.println(collect);

    }
}
