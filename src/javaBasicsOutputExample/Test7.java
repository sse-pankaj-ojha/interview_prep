package javaBasicsOutputExample;

public class Test7 {

    static void methodA() throws ArithmeticException {
        int a = 10 / 0; // ArithmeticException
    }

    static void methodB() throws Exception {
        methodA();
    }

    public static void main(String[] args) {
        try {
            methodB();
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException in main");
        } catch (Exception e) {
            System.out.println("Caught Exception in main");
        }
        System.out.println("Program continues...");
    }
}
/*
Step-by-step execution
    main() calls methodB()
    methodB() calls methodA()
    methodA() does 10 / 0 → ArithmeticException is thrown.
    methodA() declares throws ArithmeticException, so it propagates the exception to methodB().
    methodB() declares throws Exception
    It does not catch the ArithmeticException, so it propagates further to main().
    main() has catch blocks
First catch (ArithmeticException e) → matches the thrown exception.
 */