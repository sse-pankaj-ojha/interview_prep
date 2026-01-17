package javaBasicsOutputExample;

class A {
    A() {
        System.out.println("A's constructor");
        show();
    }

    void show() {
        System.out.println("A's show()");
    }
}

class B extends A {
    int x = 10;

    B() {
        System.out.println("B's constructor");
    }

    void show() {
        System.out.println("B's show(), x = " + x);
    }
}

public class Test2 {
    public static void main(String[] args) {
        A obj = new B();
    }
}

/*
A's constructor
B's show(), x = 0
B's constructor

show() is overridden in B, and Java uses dynamic dispatch, so it calls B’s show() even though we’re still inside A’s constructor.
However, B’s fields (like x) aren’t initialized yet — they still have their default values (for an int, that’s 0).

 */