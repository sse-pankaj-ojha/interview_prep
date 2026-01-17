package java8;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class LambdaImpl {
    static void main() {
        Stream<String> lines = Stream.of("a.txt", "b.txt");

        //cannot throw checked exception directly in lambda
        /*
            lines.map(file ->
            new String(Files.readAllBytes(Paths.get(file))))
            .forEach(System.out::println);
          */

        lines.map(file -> {
            try {
                return new String(Files.readAllBytes(Paths.get(file)));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }).forEach(System.out::println);
    }
}
//Lambda Internal Working -->
/*
Lambda expressions are implemented using invokedynamic instruction in the Java bytecode.
It does not create any class files for lambda expressions.
it will be anonymous function object created at runtime.
This is done in 2 steps:
1. When the lambda expression is encountered, the compiler generates a method that contains the code of the lambda expression.
2. At runtime, the invokedynamic instruction is used to create an instance of a functional interface that points to the generated method.

LambdaMetaFactory is a special factory method that is used to create instances of functional interfaces for lambda expressions.
meta factory takes care of linking the lambda expression to the generated method and creating the appropriate functional interface instance.

 */