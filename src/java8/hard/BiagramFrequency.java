package java8.hard;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BiagramFrequency {
    static void main() {
        String str = "Java is Great and java is fun. Java is powerful !!";
        String[] words = str.toLowerCase().replaceAll("[^a-z\\s]", "")
                .split(" ");

        Map<String, Long> collect = IntStream.range(0, words.length - 1)
                .mapToObj(i -> words[i] + " " + words[i + 1])
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println(collect);

    }
}
