package strings;

import java.util.Arrays;

public class SortedChar {
    static void main() {
        String s = "pankaj";

        Arrays.stream(s.split("")).sorted()
                .forEach(System.out::println);

    }
}
