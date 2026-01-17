package java8.intermediate.a;

import java8.Employee;

import java.util.Comparator;
import java.util.List;

public class SortBySalary {
    static void main() {
        Employee e1 = new Employee("Pankaj", 32, 70000);
        Employee e2 = new Employee("Amit", 33, 60000);
        Employee e3 = new Employee("Ranu", 30, 75000);
        Employee e4 = new Employee("Dheeraj", 42, 90000);

        List<Employee> empList  = List.of(e1, e2, e3, e4);

        Comparator<Employee> salaryComparator = Comparator.comparingDouble(Employee::getSalary);

        List<Employee> sortedEmpList = empList.stream()
                .sorted(salaryComparator)
                .toList();
        System.out.println(sortedEmpList);

        List<Employee> sortedEmpListDesc = empList.stream()
                .sorted(salaryComparator.reversed())
                .toList();
        System.out.println(sortedEmpListDesc);
    }
}
