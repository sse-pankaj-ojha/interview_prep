package java8;

import java.util.List;
import java.util.stream.Collectors;

public class EmployeeSalaryFilter {
    static void main() {
        List<Department> departments = List.of(
                new Department("HR", List.of(
                        new Employee("Alice", 30, 55000),
                        new Employee("Bob", 25, 45000)
                )),
                new Department("IT", List.of(
                        new Employee("Charlie", 28, 60000),
                        new Employee("David", 35, 72000)
                )),
                new Department("Finance", List.of(
                        new Employee("Eve", 40, 68000),
                        new Employee("Frank", 32, 48000)
                ))

        );

        List<String> names = departments.stream()
                .flatMap(department -> department.getEmployees().stream())
                                .filter(employee -> employee.getSalary() > 50000)
                                .map(Employee::getName)
                                .collect(Collectors.toList());

        System.out.println(names);
    }
}
