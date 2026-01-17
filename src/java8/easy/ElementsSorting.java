package java8.easy;

import java.util.Comparator;
import java.util.List;

public class ElementsSorting {
    static void main() {
        List<Integer> numbers = List.of(3,6,12,9,5,0,8,2,15);
        List<Integer> ascSorting =  numbers.stream()
                .sorted()
                .toList();

        System.out.println("Ascending Sorting: " + ascSorting);

        List<Integer> descSorting =  numbers.stream()
                .sorted(Comparator.reverseOrder())
                .toList();

        System.out.println("Descending Sorting: " + descSorting);

    }
}
