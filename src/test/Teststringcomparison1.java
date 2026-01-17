package test;

public class Teststringcomparison1 {
    public static void main(String args[]) {
        String s1 = "Sachin";
        String s2 = "Sachin";
        String s3 = new String("Sachin");
        String s4 = "Saurav";
        System.out.println(s1.equals(s2));// True
        System.out.println(s1 == s2); // True
        System.out.println(s1.equals(s3)); //True
        System.out.println(s1==s3); //False
        System.out.println(s1.equals(s4)); // False
    }
}
// equals --> does value comparison
// == address/reference comparison