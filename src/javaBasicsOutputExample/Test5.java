package javaBasicsOutputExample;

class A1 {
    int x = 10;
    A1() {
        show();
    }
    void show() {
        System.out.println("A show: " + x);
    }
}

class B1 extends A1 {
    int x = 20;
    void show() {
        System.out.println("B show: " + x);
    }
}

public class Test5 {
    public static void main(String[] args) {
        new B1();
    }
}

/*
B show: 0
 */