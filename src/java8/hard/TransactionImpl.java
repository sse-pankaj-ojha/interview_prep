package java8.hard;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

// Day with Highest Spending
public class TransactionImpl {
    static void main() {
        List<Transactions> transactionsList = List.of(
                new Transactions("T1", LocalDate.of(2024, 1, 1), 300.0),
                new Transactions("T2", LocalDate.of(2024, 1, 1), 200.0),
                new Transactions("T3", LocalDate.of(2024, 1, 2), 500.0),
                new Transactions("T4", LocalDate.of(2024, 1, 2), 300.0),
                new Transactions("T5", LocalDate.of(2024, 1, 3), 100.0));


        Map<LocalDate, Double> collect = transactionsList.stream()
                .collect(Collectors.groupingBy(Transactions::getDate, Collectors.summingDouble(Transactions::getAmount)));

        System.out.println(collect);
        Optional<Map.Entry<LocalDate, Double>> max = collect.entrySet().stream()
                .max(Map.Entry.comparingByValue());
        System.out.println(max.get());



    }
}
