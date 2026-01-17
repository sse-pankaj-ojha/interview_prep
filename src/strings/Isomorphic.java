package strings;

import java.util.HashMap;
import java.util.Map;

public class Isomorphic {
    static void main() {
        String s1 = "paper", s2 = "title";
        boolean b = areIsomorphic (s1, s2);
        System.out.println(b);
    }

    public static boolean areIsomorphic(String s1, String s2) {//97 -> 0
        if (s1.length() != s2.length()) return false;
        Map<Character, Character> mapCh = new HashMap<>();

        int idx = 0;
        for (char c : s1.toCharArray()) {
            if(mapCh.containsKey(c)){
                if(s2.charAt(idx) != mapCh.get(c)){
                    return false;
                }
            }else if(mapCh.containsValue(s2.charAt(idx))){
                return false;
            }
            mapCh.put(c, s2.charAt(idx));
            idx++;
        }
        return true;
    }
}
