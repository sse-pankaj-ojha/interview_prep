package java8;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SecondMaxFrequency {
    static void main() {
        List<Integer> numbers = List.of(1, 2, 3, 1, 3, 1);

        numbers.stream()
                .collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
                .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed())
                .limit(2)
                .skip(1)
                .forEach(e -> System.out.println(e.getKey()));


    }
}
//given a list of Integer. Find element with 2nd maximum frequency.
//Ex: {1,2,3,1,3, 1} Out: 3, as 1-> 3 times, 3-> 2 times