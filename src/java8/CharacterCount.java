package java8;

import java.util.Arrays;
import java.util.stream.Collectors;

public class CharacterCount {
    static void main() {
        String s = "aabbbccccdee";
        String result = Arrays.stream(s.split(""))
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
                .map(e -> e.getKey() + "-" + e.getValue())
                .collect(Collectors.joining(", "));
        System.out.println(result);
    }
}
//.aabbbccccdee = a-2, b-3, c-4,d-1,e-2 using Java8 streams