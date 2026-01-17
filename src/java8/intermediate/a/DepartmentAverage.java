package java8.intermediate.a;

import java8.intermediate.Employee;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class DepartmentAverage {
    static void main() {

        List<Employee> employees = List.of(
                new Employee("Alice", 30, 70000, "HR"),
                new Employee("Bob", 25, 60000, "IT"),
                new Employee("Charlie", 28, 80000, "IT"),
                new Employee("David", 35, 90000, "Finance"),
                new Employee("Eve", 32, 75000, "HR")
        );

        Map<String, List<Employee>> collect = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        System.out.println(collect);

        collect.forEach((dept, deptEmployees) -> {
            double average = deptEmployees.stream()
                    .mapToDouble(Employee::getSalary)
                    .average().orElse(0.0);
            System.out.println("department :: " + dept + " average salary :: " + average);
        });

        // Another way to calculate average salary by department
        Map<String, Double> collect1 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(collect1);

        Map<String, Optional<Employee>> collect2 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));

        System.out.println(collect2);

        Map<String, Optional<Employee>> collect3 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.minBy(Comparator.comparingDouble(Employee::getSalary))));

        System.out.println(collect3);
    }
}
