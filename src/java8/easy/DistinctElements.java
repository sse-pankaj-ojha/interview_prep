package java8.easy;

import java.util.List;

public class DistinctElements {
    static void main() {
        List<Integer> numbers = List.of(1,2,3,4,3,5,6,4,5,7,8,1,9,0,1,3,4);
        List<Integer> results = numbers.stream()
                .distinct()
                .toList();

        System.out.println(results);
    }
}
