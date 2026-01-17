package java8.intermediate.b;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NonRepeatingChar {
    static void main() {

        String str = "swisswijava";

        Map.Entry<Character, Long> characterLongEntry = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new ,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .findFirst()
                .orElseThrow();

        System.out.println(characterLongEntry.getKey());
    }
}
