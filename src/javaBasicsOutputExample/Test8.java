package javaBasicsOutputExample;

public class Test8 {
    static void main() {
        String s1 = "Hello";
        String s2 = "Hel" + "lo";
        System.out.println(s1 == s2);//true
        System.out.println(s1.equals(s2));//true


        String s3 = "Hello";
        String s4 = "Hel";
        String s5 =  s4 + "lo";
        System.out.println(s3 == s5);//false
        System.out.println(s3.equals(s5));//true



    }
}
/*
When string concatenation happens at compile time (both operands are literals), the result is stored in the SCP and reused.
When string concatenation happens at runtime  (If any part is a variable), then New object created on heap, not SCP
 */
