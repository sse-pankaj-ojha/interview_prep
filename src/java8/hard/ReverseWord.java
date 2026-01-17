package java8.hard;

import java.util.Arrays;
import java.util.List;

public class ReverseWord {
    static void main() {
        String input = "Hello World from Java 8 Streams";
        List<String> list = Arrays.stream(input.split(" "))
                .map(word -> new StringBuilder(word).reverse().toString())
                .toList();

        String result = String.join(" ", list);
        System.out.println(result);


    }
}
