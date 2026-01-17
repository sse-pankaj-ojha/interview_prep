package java8;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SumAndMaxUsingReduce {
    static void main() {
        List<Integer> list  = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Integer reduce = list.stream()
                .reduce(0, Integer::sum);
        System.out.println(reduce);


        Optional<Integer> max = list.stream().reduce(Math::max);
        System.out.println(max.get());
    }
}
