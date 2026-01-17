package java8.hard;

import java8.intermediate.Employee;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostFrequentFirstLetter {
    static void main() {
        List<Employee> employeeList = List.of(
                new Employee("John",30,50000,"IT"),
                new Employee("Jane",28,60000,"HR"),
                new Employee("Doe",35,70000,"IT"),
                new Employee("Smith",40,80000,"Finance"),
                new Employee("Emily",32,75000,"HR"),
                new Employee("Michael",29,72000,"IT"),
                new Employee("Jessica",27,68000,"Finance"),
                new Employee("Daniel",45,90000,"IT")
        );

        List<Character> list = employeeList.stream()
                .map(employee -> employee.getName().charAt(0))
                .toList();

        System.out.println(list);

        Optional<Map.Entry<Character, Long>> max = list
                .stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue());

        System.out.println(max.get());
    }
}
