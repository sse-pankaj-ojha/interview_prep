package javaBasicsOutputExample;

public class StringTricky {
    public static void main(String[] args) {
        String s1 = "Java";
        String s2 = new String("Java");
        StringBuilder sb = new StringBuilder("Java");

        System.out.println(s1 == s2); // false
        System.out.println(s1.equals(s2)); // true
        System.out.println(s1.equals(sb)); //false
        System.out.println(s1.contentEquals(sb)); //true

        //System.out.println(Integer.MAX_VALUE);
       // System.out.println(Integer.MIN_VALUE);
    }
}
/*
String.equals(Object o) first checks if o is a String instance.
Since it’s not (StringBuilder ≠ String), it returns false right away.
 */