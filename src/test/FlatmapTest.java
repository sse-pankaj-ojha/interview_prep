package test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class FlatmapTest {
    static void main() {
        List<Integer> list = List.of(7,9,56,25,36,58,33,4);

        List<List<Integer>> newList = new ArrayList<>();
        newList.add(list);


        int sum = newList.stream()
                .flatMap(Collection::stream)
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println(sum);
    }
}
