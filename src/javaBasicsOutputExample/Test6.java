package javaBasicsOutputExample;

class Parent111 {
    static void greet() {
        System.out.println("Parent greet");
    }

    final void sayHello() {
        System.out.println("Parent hello");
    }
}

class Child111 extends Parent111 {
    static void greet() {
        System.out.println("Child greet");
    }

    // void sayHello() {  // ❌ Uncommenting this line gives error
    //     System.out.println("Child hello");
    // }
}

public class Test6 {
    public static void main(String[] args) {
        Parent111 p = new Child111();
        p.greet();
        p.sayHello();
    }
}

/*
Parent greet
Parent hello

✅ Static methods → Not truly inherited, just hidden — the call depends on the reference type, not the object.
✅ Final methods → Inherited, but cannot be overridden, so the parent version always runs.
 */