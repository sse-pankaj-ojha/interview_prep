package javaBasicsOutputExample;

public class DefaultInInterface implements interface1, interface2 {
    void main() {
        test1();
        test2();
        interface1.test3();
        interface2.test3();
    }

    @Override
    public void test1() {
        interface1.super.test1();
    }

    @Override
    public void test2() {
        System.out.println("Abstract Method");
    }
}

interface interface1{
    default void test1(){
        System.out.println("interface A");
    }
    abstract void test2();

    static void test3(){
        System.out.println("interface A :: test3");
    }
}

interface interface2{
    default void test1(){
        System.out.println("interface B");
    }
    abstract void test2();

    static void test3(){
        System.out.println("interface B :: test3");
    }
}