package test;

import java.util.HashMap;

public class HashMapTest {
    static void main() {
        String s1 = "John";
        String s2 = new String("John");
        HashMap<String, Integer> map = new HashMap<>();
        map.put(s1, 20);
        map.put(s2, 30);
        System.out.println(map.size());
    }
}
