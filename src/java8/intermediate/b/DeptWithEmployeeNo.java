package java8.intermediate.b;

import java8.intermediate.Employee;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DeptWithEmployeeNo {
    static void main() {
        List<Employee> employeeList = List.of(
                new Employee("John",30,50000,"IT"),
                new Employee("Jane",28,60000,"HR"),
                new Employee("Doe",35,70000,"IT"),
                new Employee("Smith",40,80000,"Finance"),
                new Employee("Emily",32,75000,"HR"),
                new Employee("Michael",29,72000,"IT")
        );

        List<Map.Entry<String, Long>> list = employeeList.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 2)
                .toList();

        System.out.println(list);
    }
}
