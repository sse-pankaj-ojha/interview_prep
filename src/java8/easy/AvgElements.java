package java8.easy;

import java.util.List;
import java.util.OptionalDouble;

public class AvgElements {
    static void main() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        OptionalDouble average = numbers.stream()
                .mapToInt(Integer::intValue)
                .average();

        System.out.println(average.getAsDouble());

        System.out.println("----");

        double avg = numbers.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);

        System.out.println(avg);
    }
}
