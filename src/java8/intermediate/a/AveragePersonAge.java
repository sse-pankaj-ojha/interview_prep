package java8.intermediate.a;

import java8.intermediate.Person;

import java.util.List;
import java.util.OptionalDouble;

public class AveragePersonAge {
    static void main() {
        Person person1 = new Person("Alice", 30);
        Person person2 = new Person("Bob", 25);
        Person person3 = new Person("Boby", 28);
        Person person4 = new Person("Charlie", 35);

        List<Person> personList = List.of(person1, person2, person3, person4);

        OptionalDouble average = personList.stream()
                .mapToInt(Person::getAge)
                .average();

        System.out.println(average.getAsDouble());
    }
}
