package javaBasicsOutputExample;

public class Test9 {
     void main() {

        test(null);

    }

    void test(String s){
        System.out.println("from String");
    }

    void test(Object s){
        System.out.println("from Object");
    }
}
