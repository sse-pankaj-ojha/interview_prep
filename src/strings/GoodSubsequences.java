package strings;

import java.util.*;

public class GoodSubsequences {
    public static void main(String[] args) {
        String s = "abca";
        List<String> res = goodSubsequences(s);
        for (String str : res) System.out.println(str);
    }

    public static List<String> goodSubsequences(String s) {
        Set<String> set = new LinkedHashSet<>();
        backtrack(s, 0, new StringBuilder(), set);

        // remove empty subsequence
        set.remove("");

        // filter only GOOD subsequences
        List<String> result = new ArrayList<>();
        for (String sub : set) {
            if (isGood(sub)) result.add(sub);
        }

        return result;
    }

    private static void backtrack(String s, int idx, StringBuilder curr, Set<String> set) {
        if (idx == s.length()) {
            set.add(curr.toString());
            return;
        }

        // do NOT take
        backtrack(s, idx + 1, curr, set);

        // take
        curr.append(s.charAt(idx));
        backtrack(s, idx + 1, curr, set);

        curr.deleteCharAt(curr.length() - 1);
    }

    // characters must appear the SAME number of times
    private static boolean isGood(String sub) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : sub.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        // all frequency values must be identical
        int k = -1;
        for (int f : freq.values()) {
            if (k == -1) k = f;
            else if (f != k) return false;
        }
        return true;
    }
}
