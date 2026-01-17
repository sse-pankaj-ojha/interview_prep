package java8.easy;

import java.util.List;
import java.util.stream.Collectors;

public class StringJoining {
    static void main() {
        List<String> elements = List.of("Pankaj", "David", "Disa", "Susan", "Aarav", "Amit" );

        String collect = elements.stream()
                .collect(Collectors.joining(","));
        System.out.println(collect);

        String collect1 = elements.stream()
                .collect(Collectors.joining(",","[","]"));
        System.out.println(collect1);
    }
}
