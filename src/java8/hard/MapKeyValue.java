package java8.hard;

import java.util.Map;
import java.util.stream.Collectors;

public class MapKeyValue {
    static void main() {
        Map<String, Integer> map = Map.of(
                "Apple", 1,
                "Banana", 2,
                "Orange", 3,
                "Grapes", 4,
                "Mango", 5,
                "Kiwi", 5
        );

        Map<Integer, String> collect = map.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getValue,
                        Map.Entry::getKey,
                        (existing, replacement) -> existing + ", " + replacement
                ));

        System.out.println(collect);

    }
}
