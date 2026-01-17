package java8.easy;

import java.util.List;

public class ElementsCount {
    static void main() {
        List<String> elements = List.of("Pankaj", "David", "Disa", "Susan", "Aarav", "Amit" );
        long count = elements.stream()
                .filter(ele -> ele.startsWith("A"))
                .count();

        System.out.println(count);
    }

}
