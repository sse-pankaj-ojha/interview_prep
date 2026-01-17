package javaBasicsOutputExample;

class Parent1 {
    static void display() {
        System.out.println("Static method in Parent");
    }

    void show() {
        System.out.println("Instance method in Parent");
    }
}

class Child1 extends Parent1 {
    static void display() {
        System.out.println("Static method in Child");
    }

    @Override
    void show() {
        System.out.println("Instance method in Child");
    }
}

public class Test3 {
    public static void main(String[] args) {
        Parent1 p = new Child1();
        p.display(); //display() is static, so it’s method hiding, not overriding.
        p.show();
    }
}

/*
Static method in Parent
Instance method in Child


 */