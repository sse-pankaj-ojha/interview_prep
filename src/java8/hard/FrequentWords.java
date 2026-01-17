package java8.hard;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FrequentWords {
    static void main() {
        String input = "This is a long string with several words. This string is meant to test the frequent words in this long string.";

        Map<String, Long> collect = Arrays.stream(input.toLowerCase()
                        .replaceAll("[^a-z\\s]", "")
                        .split(" "))
                .collect(Collectors.groupingBy(Function.identity(), TreeMap::new ,Collectors.counting()));

        System.out.println(collect);

        collect.entrySet()
                .stream().sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(3)
                .forEach(System.out::println);

    }
}
