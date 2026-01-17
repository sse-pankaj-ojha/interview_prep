package java8.hard;

import java.util.List;
import java.util.stream.IntStream;

public class SlidingWindowAverage {
    static void main() {
        List<Integer> input = List.of(8,15,23,16,25,14,10,20);
        int windowSize = 3;

        List<Double> list = IntStream.range(0, input.size() - (windowSize - 1))
                .mapToObj(i -> input.subList(i, i + windowSize))
                .map(window -> window.stream()
                        .mapToInt(Integer::intValue)
                        .average().orElse(0.0)).toList();

        System.out.println(list);
    }
}
