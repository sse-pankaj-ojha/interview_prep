package javaBasicsOutputExample;

class Parent {
    int value = 10;
    void show() {
        System.out.println("Parent show: " + value);
    }
}

class Child extends Parent {
    int value = 20;
    void show() {
        System.out.println("Child show: " + value);
    }
}

public class Test {
    public static void main(String[] args) {
        Parent p = new Child();
        p.show();//Calls the overridden method in Child (because method calls are runtime polymorphic).
        System.out.println("Value: " + p.value);//Accesses the variable from the reference type, not the object type. Variables are compile-time bound, not runtime polymorphic.So it takes value from Parent (which is 10).
    }
}

/*
Child show: 20
Value: 10
 */