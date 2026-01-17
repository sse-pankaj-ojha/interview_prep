package java8.intermediate.b;

import java8.intermediate.Employee;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class HighestSalaryByDept {
    static void main() {

        List<Employee> employeeList = List.of(
            new Employee("John",30,50000,"IT"),
            new Employee("Jane",28,60000,"HR"),
            new Employee("Doe",35,70000,"IT"),
            new Employee("Smith",40,80000,"Finance"),
            new Employee("Emily",32,75000,"HR")
        );

        Map<String, Optional<Employee>> collect = employeeList.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));

        collect.forEach((key, value) -> System.out.println(key + " : " + value.get().getName() + " with salary " + value.get().getSalary()));


    }
}
