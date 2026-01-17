package test;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class HashSetDemo {
    static void main() {
        Set<Student> students = new TreeSet<>();

        students.add(new Student(1));
        students.add(new Student(3));
        students.add(new Student(4));
        students.add(new Student(1));
        students.add(new Student(3));

        System.out.println(students.size());//5
    }
}

class Student implements Comparable<Student>{
    int rollNumber;
    Student(int n){
        rollNumber = n;
    }

    @Override
    public int compareTo(Student o) {
        return -1;
    }
}