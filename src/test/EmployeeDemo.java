package test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class EmployeeDemo {
    public static void main(String[] args){
        Employee e1 = new Employee("Sravan", 23, "Hyderabad", 7, "Delivery");
        Employee e2 = new Employee("Vishwas", 145, "Bangalore", 20, "Production");
        Employee e3 = new Employee("Suvit", 67, "Pune", 12, "Core");
        Employee e4 = new Employee("Dhiraj", 5236, "Pune", 15, "Core");
        Employee e5 = new Employee("Anshu", 74545, "Pune", 9, "Delivery");
        Employee e6 = new Employee("Pulkit", 15556, "Bangalore", 14, "Delivery");
        Employee e7 = new Employee("Anuradha", 7852, "Pune", 14, "Production");
        Employee e8 = new Employee("Srikrishna", 6712, "Hyderabad", 11, "Production");
        Employee e9 = new Employee("Vidya", 2147, "Bangalore", 5, "Core");
        Employee e10 = new Employee("Kunal", 12365, "Bangalore", 8, "Production");
        Employee e11 = new Employee("Prashant", 2547, "Hyderabad", 6, "Production");
        Employee e12 = new Employee("Walter", 62112, "Hyderabad", 10, "Delivery");

        List<Employee> empList = Arrays.asList(e1, e2, e3, e4, e5, e6, e7, e8, e9, e10, e11, e12);

        empList.stream().filter(e ->
        {
           System.out.println("Filtering");
            return e.getCity().startsWith("P");
        });


        List<String> list = empList.stream()
                .sorted(Comparator.comparing(Employee::geteName))
                .map(Employee::geteName)
                .toList();
        System.out.println(list);
    }
}

class Employee {
    private String eName;
    private int salary;
    private String city;
    private int points;
    private String department;

    public Employee(String eName, int salary, String city, int points, String department) {
        this.eName = eName;
        this.salary = salary;
        this.city = city;
        this.points = points;
        this.department = department;
    }

    public String geteName() {
        return eName;
    }

    public void seteName(String eName) {
        this.eName = eName;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }


}