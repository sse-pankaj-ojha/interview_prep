package java8.hard;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

public class LongestWord {
    static void main() {
        String str = "The quick brown fox jumps over the lazy dog!";
        Optional<String> max = Arrays.stream(str.toLowerCase()
                        .replaceAll("[^a-z\\s]", "")
                        .split(" "))
                .max(Comparator.comparing(String::length));

        System.out.println(max);


    }
}
