package test;

class Parent{
    void msg()throws ArithmeticException {
        System.out.println("parent method");
    }
}
public class Test11 extends Parent{
    void msg() {//throws Exception {
        System.out.println("child method");
    }

    public static void main(String args[]) {
        Parent p = new Test11();

        try {
            p.msg();
        }
        catch (Exception e){}
    }
}