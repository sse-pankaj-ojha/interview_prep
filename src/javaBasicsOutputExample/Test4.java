package javaBasicsOutputExample;

class Parent11 {
    int x = 10;
    static int y = 20;

    static {
        System.out.println("Parent static block");
    }

    {
        System.out.println("Parent instance block");
    }

    Parent11() {
        System.out.println("Parent constructor");
    }
}

class Child11 extends Parent11 {
    int a = 30;
    static int b = 40;

    static {
        System.out.println("Child static block");
    }

    {
        System.out.println("Child instance block");
    }

    Child11() {
        System.out.println("Child constructor");
    }

    public static void main(String[] args) {
        new Child11();
    }
}

/*
Parent static block
Child static block
Parent instance block
Parent constructor
Child instance block
Child constructor
 */