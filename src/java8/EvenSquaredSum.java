package java8;

import java.util.List;
import java.util.Optional;

public class EvenSquaredSum {
    static void main() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Optional<Integer> sum = numbers.stream()
                .filter(n -> n%2 ==0)
                .map(n -> n*n)
                .reduce(Integer::sum);

      System.out.println(sum.get());
    }
}
